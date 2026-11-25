package commands.slashCommands.registry

import ai.systemCharacters.Hank
import commands.helpers.polls.Poll
import commands.helpers.polls.PollResponses
import commands.slashCommands.SlashCommand
import dev.kord.core.behavior.interaction.response.respond
import dev.kord.rest.builder.interaction.string
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import kotlin.time.Duration
import kotlin.time.Duration.Companion.days

@Suppress("UNUSED")
object PollCommand : SlashCommand(
	name = "poll",
	description = "Create the best polls on Discord",
	args = {
		string("question", "Pretty self-explanatory") {
			required = true
			maxLength = 250
		}
		string("option1", "Option 1") {
			required = true
			maxLength = 200
		}
		string("option2", "Option 2") {
			required = true
			maxLength = 200
		}
		string("option3", "Option 3") { maxLength = 200 }
		string("option4", "Option 4") { maxLength = 200 }
		string("option5", "Option 5") { maxLength = 200 }
		string("option6", "Option 6") { maxLength = 200 }
		string("option7", "Option 7") { maxLength = 200 }
		string("duration", "How long the poll stays open (default: 1 day)") {
			choice("30 minutes", "30m")
			choice("1 hour", "1h")
			choice("6 hours", "6h")
			choice("12 hours", "12h")
			choice("1 day", "1d")
			choice("3 days", "3d")
			choice("7 days", "7d")
		}
		string("custom-duration", "Custom duration instead of the preset, e.g. 1d12h (max 7 days)")
	},
	run = {
		val response = deferPublicResponse()

		val options = (1..7).mapNotNull { index ->
			command.strings["option$index"]?.takeIf { it.isNotBlank() }
		}

		val poll = Poll(
			command.strings["question"]!!,
			responses = PollResponses.Options(
				values = options,
				votes = IntArray(options.size)
			),
            runCatching {
                Duration.parse(command.strings["custom-duration"]?.takeIf { it.isNotBlank() } ?: command.strings["duration"] ?: "1d").coerceAtMost(7.days)
            }.getOrElse { Hank.error<IllegalArgumentException>(
	            response,
	            "Invalid time format",
	            "We are currently in the command \"poll\" and the user entered an invalid custom duration. A duration is a number followed by a unit: s (seconds), m (minutes), h (hours) or d (days), and parts can be combined, e.g. 30m, 12h, 1d or 1d12h; ISO-8601 like PT6H also works. Anything above 7 days is capped at 7 days. Explain this format to the user in character.") } as Duration
		)

		GlobalScope.launch { poll.start(kord, user) }

		response.respond { content = "Poll created" }

		response
	}
)