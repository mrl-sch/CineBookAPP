const resetPassword = document.getElementById("resetPassword");
const suspend = document.getElementById("suspend");
const confirmation = document.getElementById("confirmation");
const deleteAccount = document.getElementById("deleteAccount");

function Confirm(message) {
    return function (event) {
        if (!confirm(message)) {
            event.preventDefault();
        }
    };
}

function CheckConfirmation() {
    deleteAccount.disabled = confirmation.value.trim() !== confirmation.dataset.expected;
}

resetPassword.addEventListener("click", Confirm("Envoyer un nouveau mot de passe à cet utilisateur ?"));
suspend.addEventListener("click", Confirm("Suspendre ce compte ? L'utilisateur ne pourra plus se connecter."));
confirmation.addEventListener("input", CheckConfirmation);
