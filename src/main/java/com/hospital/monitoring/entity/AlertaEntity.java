package com.hospital.monitoring.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "ALERTAS")
public class AlertaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ID_PACIENTE", nullable = false)
    private String idPaciente;

    @Column(name = "TIPO_SIGNO", nullable = false)
    private String tipoSigno;

    @Column(name = "VALOR", nullable = false)
    private Double valor;

    @Column(name = "FECHA_HORA", nullable = false)
    private String fechaHora;

    @Column(name = "ESTADO_ALERTA", nullable = false)
    private String estadoAlerta;

    public AlertaEntity() {
    }

    public AlertaEntity(String idPaciente, String tipoSigno, Double valor, String fechaHora, String estadoAlerta) {
        this.idPaciente = idPaciente;
        this.tipoSigno = tipoSigno;
        this.valor = valor;
        this.fechaHora = fechaHora;
        this.estadoAlerta = estadoAlerta;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getIdPaciente() {
        return idPaciente;
    }

    public void setIdPaciente(String idPaciente) {
        this.idPaciente = idPaciente;
    }

    public String getTipoSigno() {
        return tipoSigno;
    }

    public void setTipoSigno(String tipoSigno) {
        this.tipoSigno = tipoSigno;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public String getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(String fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getEstadoAlerta() {
        return estadoAlerta;
    }

    public void setEstadoAlerta(String estadoAlerta) {
        this.estadoAlerta = estadoAlerta;
    }

    @Override
    public String toString() {
        return "AlertaEntity{" +
                "id=" + id +
                ", idPaciente='" + idPaciente + '\'' +
                ", tipoSigno='" + tipoSigno + '\'' +
                ", valor=" + valor +
                ", fechaHora='" + fechaHora + '\'' +
                ", estadoAlerta='" + estadoAlerta + '\'' +
                '}';
    }
}
