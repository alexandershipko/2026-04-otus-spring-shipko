Требования к реализации:

Данное задание выполняется на основе одного из реализованных Web-приложений

1. Подключить Spring Boot Actuator в приложение. +
2. Включить метрики, healthchecks и logfile. +
3. Реализовать свой собственный HealthCheck индикатор +
4. UI для данных от Spring Boot Actuator реализовывать не нужно.
5. Опционально: переписать приложение на HATEOAS принципах с помощью Spring Data REST Repository

---------------------------
admin / adminpass

user / userpass
alice / alicepass                                                                                                                                                                                                                                          
bob / bobpass

---------------------------


### Spring Boot Actuator

| Эндпоинт | Назначение |
|---|---|
| [Actuator](http://localhost:8080/actuator) | Доступные эндпоинты |
| [Health](http://localhost:8080/actuator/health) | Состояние приложения |
| [Library](http://localhost:8080/actuator/health/library) | Собственный индикатор |
| [Metrics](http://localhost:8080/actuator/metrics) | Метрики |
| [Logfile](http://localhost:8080/actuator/logfile) | Логи приложения |


### CPU

| Эндпоинт | Что показывает |
|---|---|
| process.cpu.usage (http://localhost:8080/actuator/metrics/process.cpu.usage) | Загрузка CPU нашим приложением |
| system.cpu.usage (http://localhost:8080/actuator/metrics/system.cpu.usage) | Общая загрузка CPU системы |
| system.cpu.count (http://localhost:8080/actuator/metrics/system.cpu.count) | Количество доступных процессоров |

Значение 0.25 соответствует загрузке 25%.

### Память

| Эндпоинт | Что показывает |
|---|---|
| jvm.memory.used (http://localhost:8080/actuator/metrics/jvm.memory.used) | Используемая память JVM |
| jvm.memory.max (http://localhost:8080/actuator/metrics/jvm.memory.max) | Максимально доступная память JVM |
| jvm.memory.committed (http://localhost:8080/actuator/metrics/jvm.memory.committed) | Выделенная JVM память |
| jvm.memory.used?tag=area:heap (http://localhost:8080/actuator/metrics/jvm.memory.used?tag=area:heap) | Используемая Heap-память |

Значения памяти возвращаются в байтах.