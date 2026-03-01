# Hazelcast

<b>Автор:</b> Оксана Котлярчук

## Файли: 

<b>Consumer.java</b> - читає дані з черги (Bounded Queue) <br>
<b>HazelcastClientApp.java</b> - читає дані з мапи (Distributed Map) без блокування <br>
<b>HazelcastNode.java</b> - нода для Hazelcast - основа проекту (змінюється для різних завдань, у звіті написано) <br>
<b>OptimisticClient.java</b> - читає дані з мапи (Distributed Map) з оптимістичним блокуванням <br>
<b>PessimisticClient.java</b> - читає дані з мапи (Distributed Map) з песимістичним блокуванням <br>
<b>Producer.java</b> - записує дані в чергу (Bounded Queue) <br>
<b>ReadValue.java</b> - дозволяє прочитати фінальне значення ключа мапи (Distributed Map)<br>