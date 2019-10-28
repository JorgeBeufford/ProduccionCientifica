function handleSubmit(args, dialog) {
    var jqDialog = jQuery('#' + dialog);
    if (args.validationFailed) {
        jqDialog.effect('shake', {times: 3}, 100);
    } else {
        PF(dialog).hide();
    }
}

$(document).ready(function () {
    jQuery('input[id*="filtroGlobal"]');
    PF('tablaArticulos').filter()
});

function mostrarEditar() {
    document.getElementById('CPublicacionBibliograficaCreateForm').style.display = "none";
}

function ocultarEditar() {
    document.getElementById('CPublicacionBibliograficaCreateForm').style.display = "block";
}

function mostrarProduccion() {
    document.getElementById('ProduccionProgramas').style.display = "block";
}

$(document).ready(function () {
    $('#datalistPublicaciones').DataTable();
});
$(document).ready(function () {
    $('#datalistInvestigadores').DataTable();
});
$(document).ready(function () {
    $('#datalistProyectos').DataTable();
});
$(document).ready(function () {
    $('#datalistGrupos').DataTable();
});
$(document).ready(function () {
    $('#ArticulosList').DataTable();
});
$(document).ready(function () {
    $('#CapitulosLibrosList').DataTable();
});
$(document).ready(function () {
    $('#LibrosList').DataTable();
});
$(document).ready(function () {
    $('#ProyectosList').DataTable();
});

function mostrarAmagarResum(id_activitat)
{
    $('#resumen-' + id_activitat).toggleClass('hidden');
}

function mostrarAmagarGrupos(id_activitat)
{
    $('#grupos-' + id_activitat).toggleClass('hidden');
}

function mostrarAmagarPalabrasClave(id_activitat)
{
    $('#palabrasClave-' + id_activitat).toggleClass('hidden');
}

function mostrarAmagarAreas(id_activitat)
{
    $('#areas-' + id_activitat).toggleClass('hidden');
}