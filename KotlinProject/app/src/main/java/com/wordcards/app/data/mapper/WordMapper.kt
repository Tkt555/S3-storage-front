package com.wordcards.app.data.mapper

import com.wordcards.app.data.dto.WordDto
import com.wordcards.app.data.dto.WordRequestDto
import com.wordcards.app.domain.model.Word
import com.wordcards.app.domain.model.WordInput

/**
 * Маппинг DTO <-> Domain Model для слов.
 */
object WordMapper {

    fun WordDto.toDomain(): Word = Word(
        id = id,
        english = english,
        russian = russian,
        transcription = transcription,
        example = example,
        createdAt = createdAt
    )

    fun List<WordDto>.toDomain(): List<Word> = map { it.toDomain() }

    fun WordInput.toRequestDto(): WordRequestDto = WordRequestDto(
        english = english,
        russian = russian,
        transcription = transcription.takeIf { it.isNotBlank() },
        example = example.takeIf { it.isNotBlank() }
    )
}
