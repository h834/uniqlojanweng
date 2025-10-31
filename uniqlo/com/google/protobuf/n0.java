package com.google.protobuf;

import com.google.protobuf.g;
import com.google.protobuf.u;
import java.io.OutputStream;

/* compiled from: MessageLite.java */
/* loaded from: classes2.dex */
public interface n0 extends o0 {

    /* compiled from: MessageLite.java */
    /* loaded from: classes2.dex */
    public interface a extends o0, Cloneable {
    }

    u.a c();

    g.f e();

    int f();

    u.a g();

    void j(CodedOutputStream codedOutputStream);

    byte[] p();

    void writeTo(OutputStream outputStream);
}
