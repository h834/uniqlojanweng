package com.google.protobuf;

import java.nio.charset.Charset;

/* compiled from: ManifestSchemaFactory.java */
/* loaded from: classes2.dex */
public final class f0 {

    /* renamed from: b, reason: collision with root package name */
    public static final a f10353b = new a();

    /* renamed from: a, reason: collision with root package name */
    public final m0 f10354a;

    /* compiled from: ManifestSchemaFactory.java */
    /* loaded from: classes2.dex */
    public class a implements m0 {
        @Override // com.google.protobuf.m0
        public final l0 a(Class<?> cls) {
            throw new IllegalStateException("This should never be called.");
        }

        @Override // com.google.protobuf.m0
        public final boolean b(Class<?> cls) {
            return false;
        }
    }

    /* compiled from: ManifestSchemaFactory.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10355a;

        static {
            int[] iArr = new int[x0.values().length];
            f10355a = iArr;
            try {
                iArr[x0.PROTO3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* compiled from: ManifestSchemaFactory.java */
    /* loaded from: classes2.dex */
    public static class c implements m0 {

        /* renamed from: a, reason: collision with root package name */
        public final m0[] f10356a;

        public c(m0... m0VarArr) {
            this.f10356a = m0VarArr;
        }

        @Override // com.google.protobuf.m0
        public final l0 a(Class<?> cls) {
            for (m0 m0Var : this.f10356a) {
                if (m0Var.b(cls)) {
                    return m0Var.a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
        }

        @Override // com.google.protobuf.m0
        public final boolean b(Class<?> cls) {
            for (m0 m0Var : this.f10356a) {
                if (m0Var.b(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    public f0() {
        m0 m0Var;
        m0[] m0VarArr = new m0[2];
        m0VarArr[0] = t.f10481a;
        try {
            m0Var = (m0) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            m0Var = f10353b;
        }
        m0VarArr[1] = m0Var;
        c cVar = new c(m0VarArr);
        Charset charset = w.f10490a;
        this.f10354a = cVar;
    }
}
