/*******************************************************************************
 * Licensed to the Apache Software Foundation (ASF) under one
 * or more contributor license agreements.  See the NOTICE file
 * distributed with this work for additional information
 * regarding copyright ownership.  The ASF licenses this file
 * to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License.  You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied.  See the License for the
 * specific language governing permissions and limitations
 * under the License.
 ******************************************************************************/
package org.apache.sling.scripting.sightly.apps.newsportal.components.slide;

import java.io.PrintWriter;
import java.util.Collection;
import javax.script.Bindings;

import org.apache.sling.scripting.sightly.render.RenderUnit;
import org.apache.sling.scripting.sightly.render.RenderContext;

public final class slide__002e__html extends RenderUnit {

    @Override
    protected final void render(PrintWriter out,
                                Bindings bindings,
                                Bindings arguments,
                                RenderContext renderContext) {
// Main Template Body -----------------------------------------------------------------------------

Object _global_model = null;
Collection var_collectionvar1_list_coerced$ = null;
_global_model = renderContext.call("use", com.karthik.newsportal.core.models.Sliding.class.getName(), obj());
out.write("<div class=\"hii\" style=\"width: 80%; margin: 40px auto; position: relative;\">\n         \n    <h2>");
{
    Object var_0 = renderContext.call("xss", renderContext.getObjectModel().resolveProperty(_global_model, "text"), "text");
    out.write(renderContext.getObjectModel().toString(var_0));
}
out.write("</h2>\n\n    <button class=\"carousel-btn prev-btn\" onclick=\"window.aemCloudSliderMove(this, -1)\" style=\"position: absolute; top: 50%; transform: translateY(-50%); left: -50px; background: #333; color: #fff; border: none; padding: 12px 18px; cursor: pointer; z-index: 10; border-radius: 50%; font-weight: bold; font-size: 18px;\">&lt;</button>\n    <button class=\"carousel-btn next-btn\" onclick=\"window.aemCloudSliderMove(this, 1)\" style=\"position: absolute; top: 50%; transform: translateY(-50%); right: -50px; background: #333; color: #fff; border: none; padding: 12px 18px; cursor: pointer; z-index: 10; border-radius: 50%; font-weight: bold; font-size: 18px;\">&gt;</button>\n\n    <div class=\"carousel-container\" style=\"overflow: hidden; width: 100%;\">\n\n        <div class=\"carousel-track\" style=\"display: flex; flex-direction: row; gap: 20px; transition: transform 0.4s ease-in-out; width: 100%;\">\n\n            ");
{
    Object var_collectionvar1 = renderContext.getObjectModel().resolveProperty(_global_model, "slides");
    {
        long var_size2 = ((var_collectionvar1_list_coerced$ == null ? (var_collectionvar1_list_coerced$ = renderContext.getObjectModel().toCollection(var_collectionvar1)) : var_collectionvar1_list_coerced$).size());
        {
            boolean var_notempty3 = (var_size2 > 0);
            if (var_notempty3) {
                {
                    long var_end6 = var_size2;
                    {
                        boolean var_validstartstepend7 = (((0 < var_size2) && true) && (var_end6 > 0));
                        if (var_validstartstepend7) {
                            if (var_collectionvar1_list_coerced$ == null) {
                                var_collectionvar1_list_coerced$ = renderContext.getObjectModel().toCollection(var_collectionvar1);
                            }
                            long var_index8 = 0;
                            for (Object slide : var_collectionvar1_list_coerced$) {
                                {
                                    boolean var_traversal10 = (((var_index8 >= 0) && (var_index8 <= var_end6)) && true);
                                    if (var_traversal10) {
                                        out.write("<div class=\"slide\" style=\"flex: 0 0 calc((100% - 40px) / 3); min-width: calc((100% - 40px) / 3); box-sizing: border-box;\">\n                <h3>");
                                        {
                                            Object var_11 = renderContext.call("xss", renderContext.getObjectModel().resolveProperty(slide, "itemtext"), "text");
                                            out.write(renderContext.getObjectModel().toString(var_11));
                                        }
                                        out.write("</h3>\n                <img");
                                        {
                                            Object var_attrvalue12 = renderContext.getObjectModel().resolveProperty(slide, "img");
                                            {
                                                Object var_attrcontent13 = renderContext.call("xss", var_attrvalue12, "uri");
                                                {
                                                    boolean var_shoulddisplayattr15 = (((null != var_attrcontent13) && (!"".equals(var_attrcontent13))) && ((!"".equals(var_attrvalue12)) && (!((Object)false).equals(var_attrvalue12))));
                                                    if (var_shoulddisplayattr15) {
                                                        out.write(" src");
                                                        {
                                                            boolean var_istrueattr14 = (var_attrvalue12.equals(true));
                                                            if (!var_istrueattr14) {
                                                                out.write("=\"");
                                                                out.write(renderContext.getObjectModel().toString(var_attrcontent13));
                                                                out.write("\"");
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        {
                                            Object var_attrvalue16 = renderContext.getObjectModel().resolveProperty(slide, "itemtext");
                                            {
                                                Object var_attrcontent17 = renderContext.call("xss", var_attrvalue16, "attribute");
                                                {
                                                    boolean var_shoulddisplayattr19 = (((null != var_attrcontent17) && (!"".equals(var_attrcontent17))) && ((!"".equals(var_attrvalue16)) && (!((Object)false).equals(var_attrvalue16))));
                                                    if (var_shoulddisplayattr19) {
                                                        out.write(" alt");
                                                        {
                                                            boolean var_istrueattr18 = (var_attrvalue16.equals(true));
                                                            if (!var_istrueattr18) {
                                                                out.write("=\"");
                                                                out.write(renderContext.getObjectModel().toString(var_attrcontent17));
                                                                out.write("\"");
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        out.write(" style=\"width: 100%; height: 250px; object-fit: cover; display: block;\"/>\n            </div>\n");
                                    }
                                }
                                var_index8++;
                            }
                        }
                    }
                }
            }
        }
    }
    var_collectionvar1_list_coerced$ = null;
}
out.write("\n\n        </div>\n    </div>\n     \n    <script type=\"text/javascript\">\n        // Expose function globally to bypass AEM Cloud Authoring lifecycle blocks\n        window.aemCloudSliderMove = window.aemCloudSliderMove || function(buttonElement, direction) {\n            // Traverse DOM upward to find the base component root scope\n            const componentRoot = buttonElement.closest('.hii');\n            if (!componentRoot) return;\n\n            const track = componentRoot.querySelector('.carousel-track');\n            const slides = componentRoot.querySelectorAll('.slide');\n            \n            const totalSlides = slides.length;\n            const visibleSlides = 3; // Number of images seen at one time\n            const maxIndex = totalSlides - visibleSlides;\n\n            // Retain slider index memory directly on the DOM element wrapper\n            let currentIndex = parseInt(track.getAttribute('data-current-idx') || '0', 10);\n            \n            currentIndex += direction;\n\n            // Strict boundary safety guards\n            if (currentIndex < 0) currentIndex = 0;\n            if (currentIndex > maxIndex) currentIndex = maxIndex;\n\n            track.setAttribute('data-current-idx', currentIndex);\n\n            // Dynamically evaluate layout slide measurements on request\n            const slideWidth = slides[0].getBoundingClientRect().width;\n            const gapSpacing = 20; \n            const totalShift = currentIndex * (slideWidth + gapSpacing);\n\n            // Shift the track horizontally left/right\n            track.style.transform = 'translateX(-' + totalShift + 'px)';\n        };\n    </script>\n</div>");


// End Of Main Template Body ----------------------------------------------------------------------
    }



    {
//Sub-Templates Initialization --------------------------------------------------------------------



//End of Sub-Templates Initialization -------------------------------------------------------------
    }

}

