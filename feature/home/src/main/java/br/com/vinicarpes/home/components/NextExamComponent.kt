package br.com.vinicarpes.home.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccessTime
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.vinicarpes.designsystem.theme.JaPasseiTheme
import br.com.vinicarpes.home.ui.ExamInfo

@Composable
fun NextExamComponent(
    modifier: Modifier = Modifier,
    examInfo: ExamInfo,
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(24.dp),
        tonalElevation = 6.dp,
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                ExamInfo(modifier = Modifier.weight(1f), info = examInfo)

                Spacer(modifier = Modifier.width(12.dp))

                StudiesProgress()
            }
        }
    }
}

@Composable
private fun ExamInfo(
    modifier: Modifier = Modifier,
    info: ExamInfo,
) {
    Column(
        modifier = modifier,
    ) {
        Text(
            text = "Próxima prova",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "TJSC - Analista",
            style = MaterialTheme.typography.headlineSmall,
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = "Tecnologia da Informação",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )

        ExamInfoList(info = info)
        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
private fun ExamInfoList(info: ExamInfo) {
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        ExamInfoItem(
            icon = {
                Icon(
                    imageVector = Icons.Outlined.CalendarMonth,
                    contentDescription = null,
                )
            },
            title = "Data",
            subtitle = info.date,
        )

        ExamInfoItem(
            icon = {
                Icon(
                    imageVector = Icons.Outlined.LocationOn,
                    contentDescription = null,
                )
            },
            title = "Local",
            subtitle = info.city,
        )

        ExamInfoItem(
            icon = {
                Icon(
                    imageVector = Icons.Outlined.AccessTime,
                    contentDescription = null,
                )
            },
            title = "Horário",
            subtitle = info.time,
        )
    }
}

@Composable
fun StudiesProgress(
    modifier: Modifier = Modifier,
    progress: Float = 0.72f,
) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center,
    ) {
        CircularProgressIndicator(
            progress = { progress },
            strokeCap = StrokeCap.Round,
            modifier = Modifier.size(120.dp),
            strokeWidth = 10.dp,
            color = MaterialTheme.colorScheme.primary,
            trackColor = MaterialTheme.colorScheme.surfaceVariant,
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = "${(progress * 100).toInt()}%",
                style = MaterialTheme.typography.headlineMedium,
            )

            Text(
                text = "Concluído",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun ExamInfoItem(
    icon: @Composable () -> Unit,
    title: String,
    subtitle: String,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier,
    ) {
        icon()

        Column(modifier = Modifier.padding(all = 4.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            Spacer(modifier = Modifier.height(2.dp))

            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 1,
            )
        }
    }
}

@Preview(device = Devices.PIXEL_7)
@Composable
private fun NextExameComponentPreview() {
    JaPasseiTheme(darkTheme = true) {
        Surface {
            NextExamComponent(
                examInfo =
                    ExamInfo(
                        date = "15 jun",
                        time = "13:00",
                        city = "Florianópolis",
                    ),
            )
        }
    }
}
