package com.google.protobuf;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.a;
import com.google.protobuf.a.AbstractC0130a;
import com.google.protobuf.g;
import com.google.protobuf.n0;
import com.google.protobuf.w;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.logging.Logger;

/* compiled from: AbstractMessageLite.java */
/* loaded from: classes2.dex */
public abstract class a<MessageType extends a<MessageType, BuilderType>, BuilderType extends AbstractC0130a<MessageType, BuilderType>> implements n0 {
    protected int memoizedHashCode = 0;

    /* compiled from: AbstractMessageLite.java */
    /* renamed from: com.google.protobuf.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC0130a<MessageType extends a<MessageType, BuilderType>, BuilderType extends AbstractC0130a<MessageType, BuilderType>> implements n0.a {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(List list, w.e eVar) {
        Charset charset = w.f10490a;
        list.getClass();
        if (list instanceof c0) {
            List<?> d5 = ((c0) list).d();
            c0 c0Var = (c0) eVar;
            int size = eVar.size();
            for (Object obj : d5) {
                if (obj == null) {
                    String str = "Element at index " + (c0Var.size() - size) + " is null.";
                    int size2 = c0Var.size();
                    while (true) {
                        size2--;
                        if (size2 < size) {
                            break;
                        } else {
                            c0Var.remove(size2);
                        }
                    }
                    throw new NullPointerException(str);
                }
                if (obj instanceof g) {
                    c0Var.o((g) obj);
                } else {
                    c0Var.add((String) obj);
                }
            }
            return;
        }
        if (list instanceof w0) {
            eVar.addAll(list);
            return;
        }
        if ((eVar instanceof ArrayList) && (list instanceof Collection)) {
            ((ArrayList) eVar).ensureCapacity(list.size() + eVar.size());
        }
        int size3 = eVar.size();
        for (Object obj2 : list) {
            if (obj2 == null) {
                String str2 = "Element at index " + (eVar.size() - size3) + " is null.";
                int size4 = eVar.size();
                while (true) {
                    size4--;
                    if (size4 < size3) {
                        break;
                    } else {
                        eVar.remove(size4);
                    }
                }
                throw new NullPointerException(str2);
            }
            eVar.add(obj2);
        }
    }

    private String r(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    @Override // com.google.protobuf.n0
    public final g.f e() {
        try {
            int q10 = ((u) this).q(null);
            g.f fVar = g.f10379b;
            byte[] bArr = new byte[q10];
            Logger logger = CodedOutputStream.f10316c;
            CodedOutputStream.b bVar = new CodedOutputStream.b(bArr, 0, q10);
            ((u) this).j(bVar);
            if (bVar.Y0() == 0) {
                return new g.f(bArr);
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e10) {
            throw new RuntimeException(r("ByteString"), e10);
        }
    }

    int h() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.protobuf.n0
    public final byte[] p() {
        try {
            int q10 = ((u) this).q(null);
            byte[] bArr = new byte[q10];
            Logger logger = CodedOutputStream.f10316c;
            CodedOutputStream.b bVar = new CodedOutputStream.b(bArr, 0, q10);
            ((u) this).j(bVar);
            if (bVar.Y0() == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e10) {
            throw new RuntimeException(r("byte array"), e10);
        }
    }

    public int q(c1 c1Var) {
        int h = h();
        if (h == -1) {
            int e10 = c1Var.e(this);
            s(e10);
            return e10;
        }
        return h;
    }

    void s(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.protobuf.n0
    public final void writeTo(OutputStream outputStream) {
        u uVar = (u) this;
        int q10 = uVar.q(null);
        Logger logger = CodedOutputStream.f10316c;
        if (q10 > 4096) {
            q10 = 4096;
        }
        CodedOutputStream.c cVar = new CodedOutputStream.c(outputStream, q10);
        uVar.j(cVar);
        if (cVar.f10321i > 0) {
            cVar.d1();
        }
    }
}
