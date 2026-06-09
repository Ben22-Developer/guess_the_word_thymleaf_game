FROM eclipse-temurin

WORKDIR /app # in /app directory, is the root directory of my spring app, where cmds like run, start, pull ... are executed

COPY <the path of the jar file created above> <explicitly state docker jar file name> # copy the app code into the docker environment

ENTRYPOINT ["java", "-jar", "<explicitly stated docker jar file name>"] # the point through which docker will start reading our app

EXPOSE 8080 # exposing the port so that docker will know the door to knock on for entering our app