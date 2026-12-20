pipeline{
 agent {
    docker { image 'maven:4.0.0-rc-7-amazoncorretto-25-debian' }
}

    stages{
      stage("build"){
       steps{
    echo "build"
}

      }
      stage("build docker"){
       steps{
    echo "build docker"

}
     }

     stage ("deploy"){
steps{

    echo  "deploy"
}
}
}
}