package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.CodedOutputStream;
import androidx.datastore.preferences.protobuf.a;
import androidx.datastore.preferences.protobuf.a.AbstractC0030a;
import androidx.datastore.preferences.protobuf.h;
import androidx.datastore.preferences.protobuf.o0;
import java.io.IOException;
import java.util.logging.Logger;

/* compiled from: AbstractMessageLite.java */
/* loaded from: classes.dex */
public abstract class a<MessageType extends a<MessageType, BuilderType>, BuilderType extends AbstractC0030a<MessageType, BuilderType>> implements o0 {
    protected int memoizedHashCode = 0;

    /* compiled from: AbstractMessageLite.java */
    /* renamed from: androidx.datastore.preferences.protobuf.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0030a<MessageType extends a<MessageType, BuilderType>, BuilderType extends AbstractC0030a<MessageType, BuilderType>> implements o0.a {
    }

    int a() {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public final h.e e() {
        try {
            w wVar = (w) this;
            int f10 = wVar.f();
            h.e eVar = h.f3133b;
            byte[] bArr = new byte[f10];
            Logger logger = CodedOutputStream.f3067c;
            CodedOutputStream.b bVar = new CodedOutputStream.b(bArr, f10);
            wVar.i(bVar);
            if (bVar.f3074f - bVar.f3075i == 0) {
                return new h.e(bArr);
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e10) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a ByteString threw an IOException (should never happen).", e10);
        }
    }

    public final int h(d1 d1Var) {
        int a10 = a();
        if (a10 == -1) {
            int e10 = d1Var.e(this);
            j(e10);
            return e10;
        }
        return a10;
    }

    void j(int i10) {
        throw new UnsupportedOperationException();
    }
}
