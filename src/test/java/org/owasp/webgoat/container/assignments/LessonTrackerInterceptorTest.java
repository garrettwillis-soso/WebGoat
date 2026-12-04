/*
 * SPDX-FileCopyrightText: Copyright © 2025 WebGoat authors
 * SPDX-License-Identifier: GPL-2.0-or-later
 */
package org.owasp.webgoat.container.assignments;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class LessonTrackerInterceptorTest {

  @Test
  void csrfPrefixIsNotStrippedForOtherAssignments() {
    assertThat(LessonTrackerInterceptor.realUsername("csrf-alice", "SqlInjectionLesson5a"))
        .isEqualTo("csrf-alice");
    assertThat(LessonTrackerInterceptor.realUsername("csrf-alice", "CSRFFeedback"))
        .isEqualTo("csrf-alice");
  }

  @Test
  void csrfPrefixIsStrippedOnlyForCsrfLogin() {
    assertThat(LessonTrackerInterceptor.realUsername("csrf-alice", "CSRFLogin")).isEqualTo("alice");
    assertThat(LessonTrackerInterceptor.realUsername("alice", "CSRFLogin")).isEqualTo("alice");
  }
}
