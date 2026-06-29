package com.hospital.monitoring.listener;

import com.hospital.monitoring.dto.AlertaDto;
import com.hospital.monitoring.entity.AlertaEntity;
import com.hospital.monitoring.repository.AlertaRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class AlertListener {

    private static final Logger log = LoggerFactory.getLogger(AlertListener.class);

    private final AlertaRepository alertaRepository;

    public AlertListener(AlertaRepository alertaRepository) {
        this.alertaRepository = alertaRepository;
    }

    @RabbitListener(queues = "${app.rabbitmq.alerts-queue-db}")
    public void recibirAlerta(AlertaDto alertaDto) {
        log.info("Recibida alerta de RabbitMQ para persistencia en base de datos: {}", alertaDto);
        try {
            AlertaEntity entity = new AlertaEntity(
                    alertaDto.getIdPaciente(),
                    alertaDto.getTipoSigno(),
                    alertaDto.getValor(),
                    alertaDto.getFechaHora(),
                    alertaDto.getEstadoAlerta()
            );
            
            AlertaEntity guardada = alertaRepository.save(entity);
            log.info("Alerta guardada exitosamente en la base de datos Oracle Cloud con ID: {}", guardada.getId());
        } catch (Exception e) {
            log.error("Error al persistir la alerta en la base de datos", e);
        }
    }
}
