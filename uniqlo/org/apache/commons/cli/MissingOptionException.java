package org.apache.commons.cli;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class MissingOptionException extends ParseException {

    /* renamed from: a, reason: collision with root package name */
    public final List f26916a;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MissingOptionException(ArrayList arrayList) {
        super(r0.toString());
        String str;
        StringBuffer stringBuffer = new StringBuffer("Missing required option");
        if (arrayList.size() == 1) {
            str = "";
        } else {
            str = "s";
        }
        stringBuffer.append(str);
        stringBuffer.append(": ");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            stringBuffer.append(it.next());
            if (it.hasNext()) {
                stringBuffer.append(", ");
            }
        }
        this.f26916a = arrayList;
    }
}
