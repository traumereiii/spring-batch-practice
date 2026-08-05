package com.safed.support.springbatchpractice.utils;

import com.safed.support.springbatchpractice.dto.SystemFailureSeverity;

import java.beans.PropertyEditor;
import java.beans.PropertyEditorSupport;

public class SystemFailureSeverityPropertyEditor extends PropertyEditorSupport {

    @Override
    public void setAsText(String text) {
        setValue(SystemFailureSeverity.valueOf(text));
    }

}
