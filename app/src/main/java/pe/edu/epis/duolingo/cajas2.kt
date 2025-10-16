
package pe.edu.epis.duolingo


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout


@Preview
@Composable
fun TestConstraintLayout() {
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