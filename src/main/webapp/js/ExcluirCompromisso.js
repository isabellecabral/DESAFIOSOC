document.addEventListener("DOMContentLoaded", () => {
    const excluirModal = document.getElementById("confirmarExclusao");
    const confirmarBtn = document.getElementById("excluir");

    excluirModal.addEventListener("show.bs.modal", (event) => {
        const button = event.relatedTarget;
        const rowid = button.getAttribute("data-rowid");
		
        const url = `excluirCompromissos.action?compromissoVo.rowid=${rowid}`;
		
        confirmarBtn.setAttribute("href", url);
    });
});