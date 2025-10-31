package io.grpc.okhttp.internal;

import java.util.ArrayList;

/* compiled from: Headers.java */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String[] f17274a;

    /* compiled from: Headers.java */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final ArrayList f17275a = new ArrayList(20);
    }

    public d(a aVar) {
        ArrayList arrayList = aVar.f17275a;
        this.f17274a = (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        String[] strArr = this.f17274a;
        int length = strArr.length / 2;
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = i10 * 2;
            String str2 = null;
            if (i11 >= 0 && i11 < strArr.length) {
                str = strArr[i11];
            } else {
                str = null;
            }
            sb2.append(str);
            sb2.append(": ");
            int i12 = i11 + 1;
            if (i12 >= 0 && i12 < strArr.length) {
                str2 = strArr[i12];
            }
            sb2.append(str2);
            sb2.append("\n");
        }
        return sb2.toString();
    }
}
