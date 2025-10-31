package org.apache.commons.cli;

import ot.e;
import ot.f;

/* loaded from: classes2.dex */
public class AlreadySelectedException extends ParseException {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AlreadySelectedException(f fVar, e eVar) {
        super(r0.toString());
        StringBuffer stringBuffer = new StringBuffer("The option '");
        stringBuffer.append(eVar.b());
        stringBuffer.append("' was specified but an option from this group has already been selected: '");
        stringBuffer.append(fVar.f26932b);
        stringBuffer.append("'");
    }
}
