package qp;

import io.grpc.okhttp.internal.d;
import java.util.ArrayList;
import java.util.Locale;

/* compiled from: Request.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final qp.a f28803a;

    /* renamed from: b, reason: collision with root package name */
    public final d f28804b;

    /* compiled from: Request.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public qp.a f28805a;

        /* renamed from: b, reason: collision with root package name */
        public final d.a f28806b = new d.a();

        public final void a(String str, String str2) {
            d.a aVar = this.f28806b;
            aVar.getClass();
            if (!str.isEmpty()) {
                int length = str.length();
                int i10 = 0;
                for (int i11 = 0; i11 < length; i11++) {
                    char charAt = str.charAt(i11);
                    if (charAt <= 31 || charAt >= 127) {
                        throw new IllegalArgumentException(String.format(Locale.US, "Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i11), str));
                    }
                }
                if (str2 != null) {
                    int length2 = str2.length();
                    for (int i12 = 0; i12 < length2; i12++) {
                        char charAt2 = str2.charAt(i12);
                        if (charAt2 <= 31 || charAt2 >= 127) {
                            throw new IllegalArgumentException(String.format(Locale.US, "Unexpected char %#04x at %d in header value: %s", Integer.valueOf(charAt2), Integer.valueOf(i12), str2));
                        }
                    }
                    while (true) {
                        ArrayList arrayList = aVar.f17275a;
                        if (i10 < arrayList.size()) {
                            if (str.equalsIgnoreCase((String) arrayList.get(i10))) {
                                arrayList.remove(i10);
                                arrayList.remove(i10);
                                i10 -= 2;
                            }
                            i10 += 2;
                        } else {
                            arrayList.add(str);
                            arrayList.add(str2.trim());
                            return;
                        }
                    }
                } else {
                    throw new IllegalArgumentException("value == null");
                }
            } else {
                throw new IllegalArgumentException("name is empty");
            }
        }
    }

    public b(a aVar) {
        this.f28803a = aVar.f28805a;
        d.a aVar2 = aVar.f28806b;
        aVar2.getClass();
        this.f28804b = new d(aVar2);
    }

    public final String toString() {
        return "Request{url=" + this.f28803a + '}';
    }
}
