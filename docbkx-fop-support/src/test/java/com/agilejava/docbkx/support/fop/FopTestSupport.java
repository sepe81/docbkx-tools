/*
 * #%L
 * Docbkx FOP Support
 * %%
 * Copyright (C) 2006 - 2014 Wilfred Springer, Cedric Pronzato
 * %%
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * 
 *      http://www.apache.org/licenses/LICENSE-2.0
 * 
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 * #L%
 */
package com.agilejava.docbkx.support.fop;

/**
 * Shared helpers for the FOP support tests.
 */
final class FopTestSupport {

  private FopTestSupport() {
  }

  /**
   * Returns the module base directory, as set by Maven or the current working directory.
   *
   * @return the base directory
   */
  static String getBasedir() {
    return System.getProperty("basedir", System.getProperty("user.dir"));
  }
}
