# $Id: q2,v 1.1.1.1 2003/04/03 11:22:51 apr Exp $

if [ -z "$JAVA_HOME" ] ; then
  JAVA=`which java`
  if [ -z "$JAVA" ] ; then
    echo "Cannot find 'java'. check your PATH."
    exit 1
  fi
  JAVA_BIN=`dirname $JAVA`
  JAVA_HOME=$JAVA_BIN/..
fi

JAVA=$JAVA_HOME/bin/java
echo "$JAVA"
echo ""

JAVA_OPTS="$JAVA_OPTS -Xms256m -Xmx1024m"

CLASSPATH=.
CLASSPATH=`echo ./mysql-connector-java-5.1.27-bin.jar | tr ' ' ':'`:$CLASSPATH

echo "Starting VcmCountReplicaCardsInBag..."

nohup $JAVA $JAVA_OPTS -cp $CLASSPATH replica.VcmCountReplicaCardsInBag $* > console.log &
