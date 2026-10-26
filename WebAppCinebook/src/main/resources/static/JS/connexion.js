const loginForm = document.getElementById("loginForm");
const registerForm = document.getElementById("registerForm");
const switchText = document.getElementById("switchText");
const switchAuth = document.getElementById("switchAuth");

function SwitchAuth() {
    const toRegister = registerForm.hidden;

    registerForm.hidden = !toRegister;
    loginForm.hidden = toRegister;
    switchText.textContent = toRegister ? "J'ai déjà un compte." : "Je n'ai pas de compte.";
    switchAuth.textContent = toRegister ? "Se connecter" : "Créer un compte";
}

switchAuth.addEventListener("click", SwitchAuth);
