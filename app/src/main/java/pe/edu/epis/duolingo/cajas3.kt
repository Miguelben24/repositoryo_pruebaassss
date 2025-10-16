package pe.edu.epis.duolingo

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout


@Preview
@Composable
fun Figura_1() {
    ConstraintLayout(modifier = Modifier.fillMaxSize().background(color = Color.White)) {
        val (box1, box2, box3, box4, box5,box6,box7) = createRefs()

        Box(
            modifier = Modifier
                .size(125.dp)
                .background(Color.Blue)
                .constrainAs(box1) {
                    start.linkTo(parent.start)
                    top.linkTo(parent.top)
                    bottom.linkTo(parent.bottom)
                    end.linkTo(parent.end)
                }
        )
        Box(
            modifier = Modifier
                .size(125.dp)
                .background(Color.Red)
                .constrainAs(box2) {
                    bottom.linkTo(box1.top)
                    end.linkTo(box1.start)
                }
        )
        Box(
            modifier = Modifier
                .size(125.dp)
                .background(Color.Yellow)
                .constrainAs(box3) {
                    bottom.linkTo(box1.top)
                    start.linkTo(box1.end)


                }
        )
        Box(
            modifier = Modifier
                .size(125.dp)
                .background(Color.Green)
                .constrainAs(box4) {
                    top.linkTo(box1.bottom)
                    start.linkTo(box1.end)
                }
        )
        Box(
            modifier = Modifier
                .size(125.dp)
                .background(Color.Gray)
                .constrainAs(box5) {
                    top.linkTo(box1.bottom)
                    end.linkTo(box1.start)
                }
        )




    }
}



@Preview
@Composable
fun Figura_2() {
    ConstraintLayout(modifier = Modifier.fillMaxSize().background(color = Color.White)) {
        val (box1, box2, box3, box4, box5,box6,box7) = createRefs()

        Box(
            modifier = Modifier
                .size(125.dp)
                .background(Color.Blue)
                .constrainAs(box1) {
                    start.linkTo(parent.start)
                    top.linkTo(parent.top)
                    bottom.linkTo(parent.bottom)
                    end.linkTo(parent.end)
                }
        )
        Box(
            modifier = Modifier
                .size(125.dp)
                .background(Color.Red)
                .constrainAs(box2) {
                    bottom.linkTo(box1.top)
                    end.linkTo(box1.start)
                }
        )
        Box(
            modifier = Modifier
                .size(125.dp)
                .background(Color.Yellow)
                .constrainAs(box3) {
                    bottom.linkTo(box1.top)
                    start.linkTo(box1.end)


                }
        )
        Box(
            modifier = Modifier
                .size(125.dp)
                .background(Color.Green)
                .constrainAs(box4) {
                    top.linkTo(box1.bottom)
                    start.linkTo(box1.end)
                }
        )
        Box(
            modifier = Modifier
                .size(125.dp)
                .background(Color.Gray)
                .constrainAs(box5) {
                    top.linkTo(box1.bottom)
                    end.linkTo(box1.start)
                }
        )
        Box(
            modifier = Modifier
                .size(125.dp)
                .background(Color.Cyan)
                .constrainAs(box6) {
                    bottom.linkTo(box2.top)
                    start.linkTo(box2.end)
                }
        )
        Box(
            modifier = Modifier
                .size(125.dp)
                .background(Color.Magenta)
                .constrainAs(box7) {
                    top.linkTo(box5.bottom)
                    start.linkTo(box2.end)
                }
        )




    }
}

@Preview
@Composable


fun Figura_3() {
    ConstraintLayout(modifier = Modifier.fillMaxSize().background(Color.White)) {
        val (box1, box2,box3,box4,box5,box6,box7,box8) = createRefs()

        Box(
            modifier = Modifier
                .size(125.dp)
                .background(Color.Blue)
                .constrainAs(box1) {
                    start.linkTo(parent.start)
                    top.linkTo(parent.top)
                    bottom.linkTo(parent.bottom)
                    end.linkTo(parent.end)
                }
        )
        Box(
            modifier = Modifier
                .size(125.dp)
                .background(Color.Red)
                .constrainAs(box2) {
                    bottom.linkTo(box1.top)
                    end.linkTo(box1.start)
                }

        )
        Box(
            modifier = Modifier
                .size(125.dp)
                .background(Color.Green)
                .constrainAs(box3) {
                    bottom.linkTo(box1.top)
                    start.linkTo(box1.end)
                }

        )
        Box(
            modifier = Modifier
                .size(125.dp)
                .background(Color.Yellow)
                .constrainAs(box4) {
                    top.linkTo(box1.bottom)
                    end.linkTo(box1.start)
                }

        )
        Box(
            modifier = Modifier
                .size(125.dp)
                .background(Color.Black)
                .constrainAs(box5) {
                    top.linkTo(box1.bottom)
                    start.linkTo(box1.end)
                }

        )
        Box(
            modifier = Modifier
                .size(41.dp)
                .background(Color.Cyan)
                .constrainAs(box6) {
                    bottom.linkTo(box1.top)
                    start.linkTo(box2.end)
                }
        )
        Box(
            modifier = Modifier
                .size(41.dp)
                .background(Color.LightGray)
                .constrainAs(box7) {
                    bottom.linkTo(box6.top)
                    start.linkTo(box6.end)
                }
        )
        Box(
            modifier = Modifier
                .size(41.dp)
                .background(Color.Magenta)
                .constrainAs(box8) {
                    bottom.linkTo(box7.top)
                    start.linkTo(box7.end)
                }
        )
    }
}

@Preview
@Composable
fun Figura_4() {
    Column(
        modifier = Modifier.background(color = Color.White)
            .fillMaxSize()
    ) {
        // Parte superior (Cyan)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .background(Color.Cyan)
            , contentAlignment = Alignment.Center
        ) {
            Text("RUSSKAYA")
        }
        Spacer(modifier = Modifier.height(30.dp))


        // Parte del medio (dos columnas: Yellow y Green)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .background(Color.Yellow)
                , contentAlignment = Alignment.Center
            )
            {
                Text("RUSSKAYA")
            }
            Spacer(modifier = Modifier.width(30.dp))

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .background(Color.Green)
                    , contentAlignment = Alignment.Center
            ) {
                Text("RUSSKAYA")
            }
        }
        Spacer(modifier = Modifier.height(30.dp))


        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .background(Color.Magenta)
            , contentAlignment = Alignment.BottomCenter
        ) {
            Text("RUSSKAYA")
        }
    }
}
/*@Preview
@Composable
fun StateSample() {
    //var = contador = rememberSaveable() { mutableStateOf(0) }
    var = contador by rememberSaveable { mutableStateOf(0) }

    Column {modifier = Modifier.fillMaxSize() }
} */






