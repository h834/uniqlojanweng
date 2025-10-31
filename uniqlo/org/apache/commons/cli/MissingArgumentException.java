package org.apache.commons.cli;

import ot.e;

/* loaded from: classes2.dex */
public class MissingArgumentException extends ParseException {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MissingArgumentException(e eVar) {
        super(r0.toString());
        StringBuffer stringBuffer = new StringBuffer("Missing argument for option: ");
        stringBuffer.append(eVar.b());
    }
}
