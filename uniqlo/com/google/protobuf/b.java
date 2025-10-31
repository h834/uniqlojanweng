package com.google.protobuf;

import com.google.protobuf.h;
import com.google.protobuf.n0;
import com.google.protobuf.u;
import java.io.FileInputStream;

/* compiled from: AbstractParser.java */
/* loaded from: classes2.dex */
public abstract class b<MessageType extends n0> implements v0<MessageType> {

    /* renamed from: a, reason: collision with root package name */
    public static final m f10335a = m.a();

    public static void c(n0 n0Var) {
        UninitializedMessageException uninitializedMessageException;
        if (!n0Var.b()) {
            if (n0Var instanceof a) {
                uninitializedMessageException = new UninitializedMessageException();
            } else {
                uninitializedMessageException = new UninitializedMessageException();
            }
            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(uninitializedMessageException.getMessage());
            invalidProtocolBufferException.f10327a = n0Var;
            throw invalidProtocolBufferException;
        }
    }

    @Override // com.google.protobuf.v0
    public final n0 a(h hVar, m mVar) {
        u d5 = ((u.b) this).d(hVar, mVar);
        c(d5);
        return d5;
    }

    @Override // com.google.protobuf.v0
    public final n0 b(FileInputStream fileInputStream) {
        h bVar;
        if (fileInputStream == null) {
            byte[] bArr = w.f10491b;
            bVar = h.d(bArr, 0, bArr.length, false);
        } else {
            bVar = new h.b(fileInputStream);
        }
        u d5 = ((u.b) this).d(bVar, f10335a);
        try {
            bVar.a(0);
            c(d5);
            return d5;
        } catch (InvalidProtocolBufferException e10) {
            e10.f10327a = d5;
            throw e10;
        }
    }
}
