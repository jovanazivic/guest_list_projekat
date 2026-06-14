// Pozadinska slika zavisi od sekcije aplikacije u kojoj se korisnik nalazi
const backgroundBySection = {
    'index.html': 'bg-home',
    '': 'bg-home',
    'guests.html': 'bg-guests',
    'new-guest.html': 'bg-guests',
    'edit-guest.html': 'bg-guests',
    'tables.html': 'bg-tables',
    'new-table.html': 'bg-tables',
    'edit-table.html': 'bg-tables'
}

// Kada se stranica učita, ubacujem pozadinsku sliku i navigaciju na vrh svake stranice
document.addEventListener("DOMContentLoaded", () => {
    const currentPage = window.location.pathname.split('/').pop()
    const bgClass = backgroundBySection[currentPage] || 'bg-home'
    document.body.insertAdjacentHTML('afterbegin', `<div class="page-bg ${bgClass}"></div>`)

    document.body.insertAdjacentHTML('afterbegin', `
        <nav class="navbar navbar-expand-lg navbar-dark navbar-wedding mb-3">
            <div class="container">
                <a class="navbar-brand fw-bold d-flex align-items-center gap-2" href="/index.html">
                    <img src="/images/Logo-no-bck.png" alt="The Guest List logo" class="navbar-logo">
                    The Guest List
                </a>
                <button class="navbar-toggler" type="button" data-bs-toggle="collapse"
                    data-bs-target="#navbarSupportedContent" aria-controls="navbarSupportedContent"
                    aria-expanded="false" aria-label="Toggle navigation">
                    <span class="navbar-toggler-icon"></span>
                </button>
                <div class="collapse navbar-collapse" id="navbarSupportedContent">
                    <ul class="navbar-nav me-auto mb-2 mb-lg-0">
                        <li class="nav-item">
                            <a class="nav-link" href="/index.html">
                                <i class="fa-solid fa-house"></i> Početna
                            </a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="/guests.html">
                                <i class="fa-solid fa-user-group"></i> Gosti
                            </a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="/tables.html">
                                <i class="fa-solid fa-chair"></i> Stolovi
                            </a>
                        </li>
                    </ul>
                </div>
            </div>
        </nav>
    `)
})

// Konfiguracija stilova za SweetAlert2 da izgleda kao Bootstrap komponenta
const bootstrapClasses = {
    popup: 'card',
    cancelButton: 'btn btn-danger',
    denyButton: 'btn btn-secondary',
    confirmButton: 'btn btn-primary'
}

// Prikazujem animaciju učitavanja dok čekam odgovor od servera
function showLoading() {
    Swal.fire({
        title: 'Podaci se učitavaju',
        text: 'Molimo sačekajte...',
        allowOutsideClick: false,
        customClass: bootstrapClasses,
        didOpen: () => {
            Swal.showLoading();
        }
    });
}

// Prikazujem dijalog za potvrdu akcije (brisanje, čuvanje...)
// msg - poruka koja se prikazuje, callback - funkcija koja se poziva ako korisnik potvrdi
function showConfirm(msg, callback) {
    Swal.fire({
        title: msg,
        showCancelButton: true,
        confirmButtonText: 'Da, nastavi',
        cancelButtonText: 'Odustani',
        icon: 'question',
        customClass: bootstrapClasses
    }).then(result => {
        if (result.isConfirmed) {
            callback()
            Swal.fire({
                title: 'Uspešno izvršeno!',
                confirmButtonText: 'U redu',
                icon: 'success',
                customClass: bootstrapClasses
            })
        }
    })
}

// Dohvatam podatke sa servera (GET zahtev) i pozivam callback sa rezultatom
async function retrieveData(url, callback) {
    showLoading()
    const rsp = await fetch(url)
    const data = await rsp.json()
    callback(data)
    Swal.close()
}

// Pomoćna funkcija koja vraća Bootstrap badge klasu na osnovu RSVP statusa
// Koristim je na svakoj stranici gde prikazujem status gosta
function getRsvpBadge(status) {
    if (status === 'CONFIRMED') return 'bg-success'
    if (status === 'DECLINED') return 'bg-danger'
    return 'bg-warning text-dark'
}

// Prevod RSVP statusa na srpski za prikaz u tabeli
function getRsvpLabel(status) {
    if (status === 'CONFIRMED') return 'Dolazi'
    if (status === 'DECLINED') return 'Ne dolazi'
    return 'Čeka odgovor'
}
