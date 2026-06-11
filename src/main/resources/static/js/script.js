// Funções auxiliares para o front-end
console.log('Sistema de Vendas carregado!');

// Validação de formulários
function validarFormulario(formId) {
    const form = document.getElementById(formId);
    if (!form) return true;

    const campos = form.querySelectorAll('[required]');
    for (let campo of campos) {
        if (!campo.value) {
            alert('Por favor, preencha todos os campos obrigatórios.');
            campo.focus();
            return false;
        }
    }
    return true;
}

// Confirmar exclusão
function confirmarExclusao(nome) {
    return confirm(`Tem certeza que deseja excluir "${nome}"?`);
}

// Formatação de moeda
function formatarMoeda(valor) {
    return new Intl.NumberFormat('pt-BR', {
        style: 'currency',
        currency: 'BRL'
    }).format(valor);
}

// Formatação de data
function formatarData(data) {
    return new Intl.DateTimeFormat('pt-BR').format(new Date(data));
}

// Máscara para CPF
function mascaraCPF(input) {
    input.value = input.value.replace(/\D/g, '')
        .replace(/(\d{3})(\d)/, '$1.$2')
        .replace(/(\d{3})(\d)/, '$1.$2')
        .replace(/(\d{3})(\d{2})$/, '$1-$2');
}

// Máscara para telefone
function mascaraTelefone(input) {
    input.value = input.value.replace(/\D/g, '')
        .replace(/(\d{2})(\d)/, '($1) $2')
        .replace(/(\d{5})(\d)/, '$1-$2');
}

// Máscara para CEP
function mascaraCEP(input) {
    input.value = input.value.replace(/\D/g, '')
        .replace(/(\d{5})(\d)/, '$1-$2');
}
