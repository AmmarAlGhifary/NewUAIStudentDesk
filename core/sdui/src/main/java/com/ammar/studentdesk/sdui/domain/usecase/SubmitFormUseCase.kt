package com.ammar.studentdesk.sdui.domain.usecase

import com.ammar.studentdesk.sdui.domain.repository.SduiRepository
import javax.inject.Inject

class SubmitFormUseCase @Inject constructor(
    private val repository: SduiRepository
) {
    operator fun invoke(formId: String, data: Map<String, String>) =
        repository.submitForm(formId, data)
}