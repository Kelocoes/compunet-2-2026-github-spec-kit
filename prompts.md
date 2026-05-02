/speckit.constitution Declara los principios de clean code, separación de responsabilidades en un backend en Spring Boot donde separamos por directorios como model, repository, services 
   y controllers principalmente. Todos los métodos de la capa de servicios deben ser probados con pruebas unitarias utiliando mockito y junit en la carpeta de test, las pruebas de          
   integración deben ser especificadas para ser probadas en postman por lo que debe de generarse y modificarse un archivo json, para comprobar que los endpoints funcionan correctamente     
   crea una carpeta llamada integration y dentro postman y http, en la carpeta http iran request de archivos .http que sí podrán ser ejecutadas por el agente, después de hbaer sido         
   validadas de esta manera, deberá generase la implementación de la prueba a nivel de colección de postman dentro de la carpeta /postman. La aplicación debe de ser desarrollada usando     
   Spring Boot con java 17, uso de streams, mappers de mappstruct si es posible, lombok en todas las entidades como DTOs y adicionales. Por cada implementación realiada posteriormente,     
   definir en una carpeta /docs cada feature con su explicación, funcionamiento esperado, inputs y outputs. La capa de servicios, repositorios, controladores deben tener definidas las      
   interfaces de cada clase, empeando con la letra I, ejemplo: IUserController y la implementación debe de estar dentro de una carpeta impl con un nombre ej: UserControllerImpl. La         
   inyección de dependencias debe ser especificada a través de lombok si es posible, con @RequiredArgsConstructor y usando private final. Siempre evitar la exposición de entidades en los        
   controladores, todo a través de dtos. Usar las dependencias definidas en @pom.xml  


Los usuarios deben poder iniciar sesión dentro del sistema.  Para poder permitir esto, el usuario debe de estar registrado especificando su información como nombre      
   de usuario, email, contraseña, biografía, por defecto se le deberá asignar el rol de `user`  