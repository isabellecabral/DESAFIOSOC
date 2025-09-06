function limparFormulario() {
    const form = document.querySelector('#formCompromisso'); // coloque id no seu form

    // Limpar inputs
    form.querySelector('input[name="compromissoVo.descricao"]').value = '';
    form.querySelector('input[name="compromissoVo.data"]').value = '';
    form.querySelector('input[name="compromissoVo.hora"]').value = '';

    // Limpar selects
    form.querySelector('select[name="compromissoVo.agendaId"]').selectedIndex = 0;
    form.querySelector('select[name="compromissoVo.funcionarioId"]').selectedIndex = 0;

    // Se estiver usando máscaras, mantém a máscara zerada
    $(form.querySelector('input[name="compromissoVo.data"]')).mask('0000-00-00');
    $(form.querySelector('input[name="compromissoVo.hora"]')).mask('00:00');
}