package com.google.protobuf;

import com.google.protobuf.u;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: ExtensionRegistryLite.java */
/* loaded from: classes2.dex */
public final class m {

    /* renamed from: b, reason: collision with root package name */
    public static volatile m f10439b;

    /* renamed from: c, reason: collision with root package name */
    public static final m f10440c = new m(0);

    /* renamed from: a, reason: collision with root package name */
    public final Map<a, u.e<?, ?>> f10441a;

    /* compiled from: ExtensionRegistryLite.java */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final Object f10442a;

        /* renamed from: b, reason: collision with root package name */
        public final int f10443b;

        public a(Object obj, int i10) {
            this.f10442a = obj;
            this.f10443b = i10;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f10442a != aVar.f10442a || this.f10443b != aVar.f10443b) {
                return false;
            }
            return true;
        }

        public final int hashCode() {
            return (System.identityHashCode(this.f10442a) * 65535) + this.f10443b;
        }
    }

    public m() {
        this.f10441a = new HashMap();
    }

    public static m a() {
        m mVar = f10439b;
        if (mVar == null) {
            synchronized (m.class) {
                mVar = f10439b;
                if (mVar == null) {
                    Class<?> cls = l.f10430a;
                    m mVar2 = null;
                    if (cls != null) {
                        try {
                            mVar2 = (m) cls.getDeclaredMethod("getEmptyRegistry", new Class[0]).invoke(null, new Object[0]);
                        } catch (Exception unused) {
                        }
                    }
                    if (mVar2 == null) {
                        mVar2 = f10440c;
                    }
                    f10439b = mVar2;
                    mVar = mVar2;
                }
            }
        }
        return mVar;
    }

    public m(int i10) {
        this.f10441a = Collections.emptyMap();
    }
}
