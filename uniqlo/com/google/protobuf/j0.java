package com.google.protobuf;

import com.google.protobuf.g0;
import java.util.Map;

/* compiled from: MapFieldSchemaLite.java */
/* loaded from: classes2.dex */
public final class j0 implements i0 {
    @Override // com.google.protobuf.i0
    public final h0 a(Object obj, Object obj2) {
        h0 h0Var = (h0) obj;
        h0 h0Var2 = (h0) obj2;
        if (!h0Var2.isEmpty()) {
            if (!h0Var.f10410a) {
                h0Var = h0Var.f();
            }
            h0Var.e();
            if (!h0Var2.isEmpty()) {
                h0Var.putAll(h0Var2);
            }
        }
        return h0Var;
    }

    @Override // com.google.protobuf.i0
    public final Object b(Object obj) {
        ((h0) obj).f10410a = false;
        return obj;
    }

    @Override // com.google.protobuf.i0
    public final g0.a<?, ?> c(Object obj) {
        return ((g0) obj).f10385a;
    }

    @Override // com.google.protobuf.i0
    public final h0 d() {
        return h0.f10409b.f();
    }

    @Override // com.google.protobuf.i0
    public final h0 e(Object obj) {
        return (h0) obj;
    }

    @Override // com.google.protobuf.i0
    public final int f(int i10, Object obj, Object obj2) {
        h0 h0Var = (h0) obj;
        g0 g0Var = (g0) obj2;
        int i11 = 0;
        if (!h0Var.isEmpty()) {
            for (Map.Entry entry : h0Var.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                g0Var.getClass();
                int w02 = CodedOutputStream.w0(i10);
                int a10 = g0.a(g0Var.f10385a, key, value);
                i11 += CodedOutputStream.y0(a10) + a10 + w02;
            }
        }
        return i11;
    }

    @Override // com.google.protobuf.i0
    public final boolean g(Object obj) {
        return !((h0) obj).f10410a;
    }

    @Override // com.google.protobuf.i0
    public final h0 h(Object obj) {
        return (h0) obj;
    }
}
