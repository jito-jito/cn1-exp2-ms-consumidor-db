package com.hospital.monitoring.dto;

public class AlertaDto {
    private String idPaciente;
    private String tipoSigno;
    private Double valor;
    private String fechaHora;
    private String estadoAlerta;

    public AlertaDto() {
    }

    public AlertaDto(String idPaciente, String tipoSigno, Double valor, String fechaHora, String estadoAlerta) {
        this.idPaciente = idPaciente;
        this.tipoSigno = tipoSigno;
        this.valor = valor;
        this.fechaHora = fechaHora;
        this.estadoAlerta = estadoAlerta;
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
        return "AlertaDto{" +
                "idPaciente='" + idPaciente + '\'' +
                ", tipoSigno='" + tipoSigno + '\'' +
                ", valor=" + valor +
                ", fechaHora='" + fechaHora + '\'' +
                ", estadoAlerta='" + estadoAlerta + '\'' +
                '}';
    }
}
