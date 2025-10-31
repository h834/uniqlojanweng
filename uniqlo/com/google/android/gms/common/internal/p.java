package com.google.android.gms.common.internal;

import androidx.annotation.NonNull;
import java.util.ArrayList;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class p {

    /* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final ArrayList f8780a;

        /* renamed from: b, reason: collision with root package name */
        public final Object f8781b;

        public /* synthetic */ a(Object obj) {
            r.j(obj);
            this.f8781b = obj;
            this.f8780a = new ArrayList();
        }

        @NonNull
        public final void a(Object obj, @NonNull String str) {
            this.f8780a.add(ag.x.h(str, "=", String.valueOf(obj)));
        }

        @NonNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder(100);
            sb2.append(this.f8781b.getClass().getSimpleName());
            sb2.append('{');
            ArrayList arrayList = this.f8780a;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                sb2.append((String) arrayList.get(i10));
                if (i10 < size - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append('}');
            return sb2.toString();
        }
    }

    public static boolean a(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj != null && obj.equals(obj2)) {
            return true;
        }
        return false;
    }
}
