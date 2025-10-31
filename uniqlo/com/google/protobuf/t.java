package com.google.protobuf;

import com.google.protobuf.u;

/* compiled from: GeneratedMessageInfoFactory.java */
/* loaded from: classes2.dex */
public final class t implements m0 {

    /* renamed from: a, reason: collision with root package name */
    public static final t f10481a = new t();

    @Override // com.google.protobuf.m0
    public final l0 a(Class<?> cls) {
        if (u.class.isAssignableFrom(cls)) {
            try {
                return (l0) u.x(cls.asSubclass(u.class)).w(u.f.BUILD_MESSAGE_INFO);
            } catch (Exception e10) {
                throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
            }
        }
        throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
    }

    @Override // com.google.protobuf.m0
    public final boolean b(Class<?> cls) {
        return u.class.isAssignableFrom(cls);
    }
}
