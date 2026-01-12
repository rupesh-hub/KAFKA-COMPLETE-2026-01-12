```bash
docker network create kafka-net
```
```bash
docker run -d \
--name zookeeper \
--network kafka-net \
-p 2181:2181 \
-e ZOOKEEPER_CLIENT_PORT=2181 \
-e ZOOKEEPER_TICK_TIME=2000 \
confluentinc/cp-zookeeper:7.5.0
```

```bash
docker run -d \
--name kafka \
--network kafka-net \
-p 9092:9092 \
-e KAFKA_BROKER_ID=1 \
-e KAFKA_ZOOKEEPER_CONNECT=zookeeper:2181 \
-e KAFKA_ADVERTISED_LISTENERS=PLAINTEXT://localhost:9092 \
-e KAFKA_OFFSETS_TOPIC_REPLICATION_FACTOR=1 \
confluentinc/cp-kafka:7.5.0
```

```shell
docker exec -it kafka bash

# KAFKA TOPICS
kafka-topics --create --topic test-topic --bootstrap-server localhost:9092 --partitions 3 --replication-factor 1
kafka-topics --list --bootstrap-server localhost:9092
kafka-topics --describe --topic test-topic --bootstrap-server localhost:9092

# EVENTS PRODUCER
kafka-console-producer --topic test-topic --bootstrap-server localhost:9092
kafka-console-producer --topic test-topic --bootstrap-server localhost:9092 --property "parse.key=true" --property "key.separator=:"
## Message as: user1:Hello There?

# EVENT CONSUMER
kafka-console-consumer --topic test-topic --bootstrap-server localhost:9092 --from-beginning

# EVENT CONSUMER WITH GROUP
kafka-console-consumer --topic test-topic --bootstrap-server localhost:9092 --group test-grp --from-beginning
kafka-consumer-groups --bootstrap-server localhost:9092 --describe --group test-grp

# Get the earliest and latest offsets for a topic
kafka-run-class kafka.tools.GetOffsetShell \
--bootstrap-server localhost:9092 \
--topic test-topic

# Check lag for a specific consumer group
kafka-consumer-groups --bootstrap-server localhost:9092 \
--describe --group test-grp

# Increase partition count from 3 to 6
kafka-topics --bootstrap-server localhost:9092 \
--alter --topic test-topic --partitions 6

# Reset a group to the earliest possible message
kafka-consumer-groups --bootstrap-server localhost:9092 \
--group test-grp --topic test-topic --reset-offsets --to-earliest --execute

# Reset to a specific point in time (Format: YYYY-MM-DDTHH:mm:SS.mmm)
kafka-consumer-groups --bootstrap-server localhost:9092 \
--group test-grp --topic test-topic --reset-offsets --to-datetime 2023-10-01T00:00:00.000 --execute

kafka-console-consumer --bootstrap-server localhost:9092 \
--topic test-topic \
--from-beginning \
--property print.timestamp=true \
--property print.key=true \
--property print.partition=true

# Reduce retention to 1 hour (3600000 ms)
kafka-configs --bootstrap-server localhost:9092 \
--alter --entity-type topics --entity-name test-topic \
--add-config retention.ms=3600000


# Quickly peek at the last 5 messages in a topic
kcat -b localhost:9092 -C -t test-topic -p 0 -o -5
```