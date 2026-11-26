// Paquete de presentacion: interfaz web del sistema, escrita 100% en Java.
package com.turismo.alquiler.controller;

import com.turismo.alquiler.dto.AlquilerDTO;
import com.turismo.alquiler.dto.BicicletaDTO;
import com.turismo.alquiler.enums.EstadoAlquiler;
import com.turismo.alquiler.enums.TipoBicicleta;
import com.turismo.alquiler.service.AlquilerService;
import com.turismo.alquiler.service.BicicletaService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datetimepicker.DateTimePicker;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

// Pantalla unica en la raiz del sitio (http://localhost:8080/).
@Route("")
@PageTitle("Alquiler de Bicicletas")
public class PanelAlquilerView extends VerticalLayout {

    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final BicicletaService bicicletaService;
    private final AlquilerService alquilerService;

    private final Grid<BicicletaDTO> tablaBicicletas = new Grid<>(BicicletaDTO.class, false);
    private final Grid<AlquilerDTO> tablaHistorial = new Grid<>(AlquilerDTO.class, false);
    private final H3 tituloHistorial = new H3("Historial de alquileres");

    private final ComboBox<BicicletaDTO> bicicletaAlquiler = new ComboBox<>("Bicicleta disponible");
    private BicicletaDTO seleccionada;

    public PanelAlquilerView(BicicletaService bicicletaService, AlquilerService alquilerService) {
        this.bicicletaService = bicicletaService;
        this.alquilerService = alquilerService;

        setPadding(true);
        setSpacing(true);

        add(new H1("Alquiler de Bicicletas"),
            new Paragraph("Santiago Ortega Bolaños · Spring Boot + MongoDB"),
            construirFormularios(),
            new H3("Bicicletas"),
            construirTablaBicicletas(),
            tituloHistorial,
            construirTablaHistorial());

        refrescarBicicletas();
    }

    // Formularios de registro de bicicleta e inicio de alquiler.
    private HorizontalLayout construirFormularios() {
        TextField codigo = new TextField("Código");
        ComboBox<TipoBicicleta> tipo = new ComboBox<>("Tipo");
        tipo.setItems(TipoBicicleta.values());
        Button registrar = new Button("Registrar bicicleta", e -> {
            ejecutar(() -> {
                BicicletaDTO creada = bicicletaService.registrarBicicleta(codigo.getValue().trim(), tipo.getValue());
                avisoOk("Bicicleta " + creada.getCodigo() + " guardada en MongoDB");
                codigo.clear();
                tipo.clear();
                refrescarBicicletas();
            });
        });
        registrar.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

        bicicletaAlquiler.setItemLabelGenerator(b -> b.getCodigo() + " · " + b.getTipo());
        TextField cliente = new TextField("Cliente");
        IntegerField horas = new IntegerField("Horas estimadas");
        horas.setValue(2);
        horas.setMin(1);
        horas.setStepButtonsVisible(true);
        DateTimePicker inicio = new DateTimePicker("Inicio");
        inicio.setValue(LocalDateTime.now().withSecond(0).withNano(0));
        Button iniciar = new Button("Iniciar alquiler", e -> {
            ejecutar(() -> {
                if (bicicletaAlquiler.getValue() == null || cliente.isEmpty() || inicio.getValue() == null
                        || horas.getValue() == null) {
                    throw new IllegalArgumentException("Completa bicicleta, cliente, inicio y horas");
                }
                AlquilerDTO a = alquilerService.iniciarAlquiler(bicicletaAlquiler.getValue().getCodigo(),
                    cliente.getValue().trim(), inicio.getValue(), horas.getValue());
                avisoOk("Alquiler iniciado para " + a.getCliente());
                cliente.clear();
                refrescarBicicletas();
                mostrarHistorial(bicicletaService.listarTodas().stream()
                    .filter(b -> b.getCodigo().equals(a.getCodigoBicicleta())).findFirst().orElse(null));
            });
        });
        iniciar.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

        HorizontalLayout fila = new HorizontalLayout(codigo, tipo, registrar, bicicletaAlquiler, cliente, horas,
            inicio, iniciar);
        fila.setDefaultVerticalComponentAlignment(Alignment.END);
        fila.getStyle().set("flex-wrap", "wrap");
        return fila;
    }

    private Grid<BicicletaDTO> construirTablaBicicletas() {
        tablaBicicletas.addColumn(BicicletaDTO::getCodigo).setHeader("Código");
        tablaBicicletas.addColumn(BicicletaDTO::getTipo).setHeader("Tipo");
        tablaBicicletas.addColumn(BicicletaDTO::getEstado).setHeader("Estado");
        tablaBicicletas.addColumn(b -> b.getFechaCreacion() == null ? "" : b.getFechaCreacion().format(FORMATO))
            .setHeader("Creada");
        tablaBicicletas.setHeight("260px");
        tablaBicicletas.addSelectionListener(ev -> mostrarHistorial(ev.getFirstSelectedItem().orElse(null)));
        return tablaBicicletas;
    }

    private Grid<AlquilerDTO> construirTablaHistorial() {
        tablaHistorial.addColumn(AlquilerDTO::getCliente).setHeader("Cliente");
        tablaHistorial.addColumn(a -> a.getHoraInicio().format(FORMATO)).setHeader("Inicio");
        tablaHistorial.addColumn(a -> a.getHoraFinEstimada().format(FORMATO)).setHeader("Fin estimado");
        tablaHistorial.addColumn(a -> a.getHoraFinReal() == null ? "—" : a.getHoraFinReal().format(FORMATO))
            .setHeader("Fin real");
        tablaHistorial.addColumn(a -> dinero(a.getCostoBase())).setHeader("Costo base");
        tablaHistorial.addColumn(a -> dinero(a.getMulta())).setHeader("Multa");
        tablaHistorial.addColumn(a -> dinero(a.getCostoTotal())).setHeader("Total");
        tablaHistorial.addColumn(AlquilerDTO::getEstado).setHeader("Estado");
        tablaHistorial.addComponentColumn(a -> {
            Button fin = new Button("Finalizar ahora", e -> ejecutar(() -> {
                AlquilerDTO r = alquilerService.finalizarAlquiler(a.getId(), LocalDateTime.now());
                avisoOk("Alquiler finalizado. Total: " + dinero(r.getCostoTotal()));
                refrescarBicicletas();
                mostrarHistorial(seleccionada);
            }));
            fin.setVisible(a.getEstado() == EstadoAlquiler.EN_CURSO);
            return fin;
        }).setHeader("Acción");
        tablaHistorial.setHeight("260px");
        return tablaHistorial;
    }

    private void refrescarBicicletas() {
        List<BicicletaDTO> todas = bicicletaService.listarTodas();
        tablaBicicletas.setItems(todas);
        bicicletaAlquiler.setItems(bicicletaService.listarDisponibles(null));
    }

    private void mostrarHistorial(BicicletaDTO bicicleta) {
        seleccionada = bicicleta;
        if (bicicleta == null) {
            tituloHistorial.setText("Historial de alquileres");
            tablaHistorial.setItems(List.of());
            return;
        }
        tituloHistorial.setText("Historial de " + bicicleta.getCodigo());
        tablaHistorial.setItems(alquilerService.obtenerHistorial(bicicleta.getCodigo()));
    }

    private static String dinero(java.math.BigDecimal valor) {
        return valor == null ? "—" : "$" + String.format("%,.0f", valor);
    }

    // Ejecuta una accion y muestra el error de negocio como aviso en pantalla.
    private void ejecutar(Runnable accion) {
        try {
            accion.run();
        } catch (RuntimeException ex) {
            Notification n = Notification.show(ex.getMessage(), 5000, Notification.Position.TOP_CENTER);
            n.addThemeVariants(NotificationVariant.LUMO_ERROR);
        }
    }

    private void avisoOk(String mensaje) {
        Notification n = Notification.show(mensaje, 3500, Notification.Position.TOP_CENTER);
        n.addThemeVariants(NotificationVariant.LUMO_SUCCESS);
    }
}
