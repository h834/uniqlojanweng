package com.google.protobuf;

import com.google.android.gms.common.api.a;
import com.google.protobuf.a;
import com.google.protobuf.n0;
import com.google.protobuf.q;
import com.google.protobuf.u;
import com.google.protobuf.u.a;
import com.google.protobuf.w;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: GeneratedMessageLite.java */
/* loaded from: classes2.dex */
public abstract class u<MessageType extends u<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends com.google.protobuf.a<MessageType, BuilderType> {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, u<?, ?>> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected i1 unknownFields = i1.f10416f;

    /* compiled from: GeneratedMessageLite.java */
    /* loaded from: classes2.dex */
    public static abstract class a<MessageType extends u<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends a.AbstractC0130a<MessageType, BuilderType> {

        /* renamed from: a, reason: collision with root package name */
        public final MessageType f10482a;

        /* renamed from: b, reason: collision with root package name */
        public MessageType f10483b;

        public a(MessageType messagetype) {
            this.f10482a = messagetype;
            if (!messagetype.B()) {
                messagetype.getClass();
                this.f10483b = (MessageType) messagetype.w(f.NEW_MUTABLE_INSTANCE);
                return;
            }
            throw new IllegalArgumentException("Default instance must be immutable.");
        }

        public static void u(u uVar, Object obj) {
            y0 y0Var = y0.f10492c;
            y0Var.getClass();
            y0Var.a(uVar.getClass()).a(uVar, obj);
        }

        @Override // com.google.protobuf.o0
        public final boolean b() {
            return u.A(this.f10483b, false);
        }

        public final Object clone() {
            MessageType messagetype = this.f10482a;
            messagetype.getClass();
            a aVar = (a) messagetype.w(f.NEW_BUILDER);
            aVar.f10483b = r();
            return aVar;
        }

        @Override // com.google.protobuf.o0
        public final u d() {
            return this.f10482a;
        }

        public final MessageType q() {
            MessageType r10 = r();
            r10.getClass();
            if (u.A(r10, true)) {
                return r10;
            }
            throw new UninitializedMessageException();
        }

        public final MessageType r() {
            if (!this.f10483b.B()) {
                return this.f10483b;
            }
            MessageType messagetype = this.f10483b;
            messagetype.getClass();
            y0 y0Var = y0.f10492c;
            y0Var.getClass();
            y0Var.a(messagetype.getClass()).b(messagetype);
            messagetype.C();
            return this.f10483b;
        }

        public final void s() {
            if (!this.f10483b.B()) {
                MessageType messagetype = this.f10482a;
                messagetype.getClass();
                MessageType messagetype2 = (MessageType) messagetype.w(f.NEW_MUTABLE_INSTANCE);
                u(messagetype2, this.f10483b);
                this.f10483b = messagetype2;
            }
        }

        public final void t(u uVar) {
            if (this.f10482a.equals(uVar)) {
                return;
            }
            s();
            u(this.f10483b, uVar);
        }
    }

    /* compiled from: GeneratedMessageLite.java */
    /* loaded from: classes2.dex */
    public static class b<T extends u<T, ?>> extends com.google.protobuf.b<T> {

        /* renamed from: b, reason: collision with root package name */
        public final T f10484b;

        public b(T t7) {
            this.f10484b = t7;
        }

        public final u d(h hVar, m mVar) {
            T t7 = this.f10484b;
            t7.getClass();
            u uVar = (u) t7.w(f.NEW_MUTABLE_INSTANCE);
            try {
                y0 y0Var = y0.f10492c;
                y0Var.getClass();
                c1 a10 = y0Var.a(uVar.getClass());
                i iVar = hVar.f10395d;
                if (iVar == null) {
                    iVar = new i(hVar);
                }
                a10.h(uVar, iVar, mVar);
                a10.b(uVar);
                return uVar;
            } catch (InvalidProtocolBufferException e10) {
                if (e10.f10328b) {
                    throw new InvalidProtocolBufferException(e10);
                }
                throw e10;
            } catch (UninitializedMessageException e11) {
                throw new InvalidProtocolBufferException(e11.getMessage());
            } catch (IOException e12) {
                if (e12.getCause() instanceof InvalidProtocolBufferException) {
                    throw ((InvalidProtocolBufferException) e12.getCause());
                }
                throw new InvalidProtocolBufferException(e12);
            } catch (RuntimeException e13) {
                if (e13.getCause() instanceof InvalidProtocolBufferException) {
                    throw ((InvalidProtocolBufferException) e13.getCause());
                }
                throw e13;
            }
        }
    }

    /* compiled from: GeneratedMessageLite.java */
    /* loaded from: classes2.dex */
    public static abstract class c<MessageType extends c<MessageType, BuilderType>, BuilderType> extends u<MessageType, BuilderType> implements o0 {
        protected q<d> extensions = q.f10449d;

        @Override // com.google.protobuf.u, com.google.protobuf.n0
        public final a c() {
            a aVar = (a) w(f.NEW_BUILDER);
            aVar.t(this);
            return aVar;
        }

        @Override // com.google.protobuf.u, com.google.protobuf.o0
        public final u d() {
            return (u) w(f.GET_DEFAULT_INSTANCE);
        }

        @Override // com.google.protobuf.u, com.google.protobuf.n0
        public final a g() {
            return (a) w(f.NEW_BUILDER);
        }
    }

    /* compiled from: GeneratedMessageLite.java */
    /* loaded from: classes2.dex */
    public static class e<ContainingType extends n0, Type> extends androidx.datastore.preferences.protobuf.f {
    }

    /* compiled from: GeneratedMessageLite.java */
    /* loaded from: classes2.dex */
    public enum f {
        GET_MEMOIZED_IS_INITIALIZED,
        SET_MEMOIZED_IS_INITIALIZED,
        BUILD_MESSAGE_INFO,
        NEW_MUTABLE_INSTANCE,
        NEW_BUILDER,
        GET_DEFAULT_INSTANCE,
        GET_PARSER
    }

    public static final <T extends u<T, ?>> boolean A(T t7, boolean z10) {
        byte byteValue = ((Byte) t7.w(f.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        y0 y0Var = y0.f10492c;
        y0Var.getClass();
        boolean c10 = y0Var.a(t7.getClass()).c(t7);
        if (z10) {
            t7.w(f.SET_MEMOIZED_IS_INITIALIZED);
        }
        return c10;
    }

    public static <E> w.e<E> D(w.e<E> eVar) {
        int i10;
        int size = eVar.size();
        if (size == 0) {
            i10 = 10;
        } else {
            i10 = size * 2;
        }
        return eVar.c(i10);
    }

    public static <T extends u<?, ?>> void E(Class<T> cls, T t7) {
        t7.C();
        defaultInstanceMap.put(cls, t7);
    }

    public static <T extends u<?, ?>> T x(Class<T> cls) {
        u<?, ?> uVar = defaultInstanceMap.get(cls);
        if (uVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                uVar = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (uVar == null) {
            u uVar2 = (u) l1.b(cls);
            uVar2.getClass();
            uVar = (T) uVar2.w(f.GET_DEFAULT_INSTANCE);
            if (uVar != null) {
                defaultInstanceMap.put(cls, uVar);
            } else {
                throw new IllegalStateException();
            }
        }
        return (T) uVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object z(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (cause instanceof Error) {
                    throw ((Error) cause);
                }
                throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean B() {
        if ((this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0) {
            return true;
        }
        return false;
    }

    public final void C() {
        this.memoizedSerializedSize &= a.e.API_PRIORITY_OTHER;
    }

    @Override // com.google.protobuf.o0
    public final boolean b() {
        return A(this, true);
    }

    @Override // com.google.protobuf.n0
    public a c() {
        a aVar = (a) w(f.NEW_BUILDER);
        aVar.t(this);
        return aVar;
    }

    @Override // com.google.protobuf.o0
    public u d() {
        return (u) w(f.GET_DEFAULT_INSTANCE);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        y0 y0Var = y0.f10492c;
        y0Var.getClass();
        return y0Var.a(getClass()).d(this, (u) obj);
    }

    @Override // com.google.protobuf.n0
    public final int f() {
        return q(null);
    }

    @Override // com.google.protobuf.n0
    public a g() {
        return (a) w(f.NEW_BUILDER);
    }

    @Override // com.google.protobuf.a
    final int h() {
        return this.memoizedSerializedSize & a.e.API_PRIORITY_OTHER;
    }

    public final int hashCode() {
        boolean z10;
        if (B()) {
            y0 y0Var = y0.f10492c;
            y0Var.getClass();
            return y0Var.a(getClass()).f(this);
        }
        if (this.memoizedHashCode == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            y0 y0Var2 = y0.f10492c;
            y0Var2.getClass();
            this.memoizedHashCode = y0Var2.a(getClass()).f(this);
        }
        return this.memoizedHashCode;
    }

    @Override // com.google.protobuf.n0
    public final void j(CodedOutputStream codedOutputStream) {
        y0 y0Var = y0.f10492c;
        y0Var.getClass();
        c1 a10 = y0Var.a(getClass());
        j jVar = codedOutputStream.f10318b;
        if (jVar == null) {
            jVar = new j(codedOutputStream);
        }
        a10.g(this, jVar);
    }

    @Override // com.google.protobuf.a
    public final int q(c1 c1Var) {
        int e10;
        int e11;
        if (B()) {
            if (c1Var == null) {
                y0 y0Var = y0.f10492c;
                y0Var.getClass();
                e11 = y0Var.a(getClass()).e(this);
            } else {
                e11 = c1Var.e(this);
            }
            if (e11 >= 0) {
                return e11;
            }
            throw new IllegalStateException(ag.x.f("serialized size must be non-negative, was ", e11));
        }
        if (h() != Integer.MAX_VALUE) {
            return h();
        }
        if (c1Var == null) {
            y0 y0Var2 = y0.f10492c;
            y0Var2.getClass();
            e10 = y0Var2.a(getClass()).e(this);
        } else {
            e10 = c1Var.e(this);
        }
        s(e10);
        return e10;
    }

    @Override // com.google.protobuf.a
    final void s(int i10) {
        if (i10 >= 0) {
            this.memoizedSerializedSize = (i10 & a.e.API_PRIORITY_OTHER) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
            return;
        }
        throw new IllegalStateException(ag.x.f("serialized size must be non-negative, was ", i10));
    }

    public final void t() {
        this.memoizedHashCode = 0;
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = p0.f10448a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(obj);
        p0.c(this, sb2, 0);
        return sb2.toString();
    }

    public final void u() {
        s(a.e.API_PRIORITY_OTHER);
    }

    public final <MessageType extends u<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> BuilderType v() {
        return (BuilderType) w(f.NEW_BUILDER);
    }

    public abstract Object w(f fVar);

    public final v0<MessageType> y() {
        return (v0) w(f.GET_PARSER);
    }

    /* compiled from: GeneratedMessageLite.java */
    /* loaded from: classes2.dex */
    public static final class d implements q.b<d> {
        @Override // com.google.protobuf.q.b
        public final p1 c() {
            throw null;
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            ((d) obj).getClass();
            return 0;
        }

        @Override // com.google.protobuf.q.b
        public final a g(n0.a aVar, n0 n0Var) {
            a aVar2 = (a) aVar;
            aVar2.t((u) n0Var);
            return aVar2;
        }

        @Override // com.google.protobuf.q.b
        public final void a() {
        }

        @Override // com.google.protobuf.q.b
        public final void b() {
        }

        @Override // com.google.protobuf.q.b
        public final void f() {
        }

        @Override // com.google.protobuf.q.b
        public final void getNumber() {
        }
    }
}
