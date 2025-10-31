package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.a;
import androidx.datastore.preferences.protobuf.o0;
import androidx.datastore.preferences.protobuf.s;
import androidx.datastore.preferences.protobuf.w;
import androidx.datastore.preferences.protobuf.w.a;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: GeneratedMessageLite.java */
/* loaded from: classes.dex */
public abstract class w<MessageType extends w<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends androidx.datastore.preferences.protobuf.a<MessageType, BuilderType> {
    private static Map<Object, w<?, ?>> defaultInstanceMap = new ConcurrentHashMap();
    protected j1 unknownFields = j1.f3168f;
    protected int memoizedSerializedSize = -1;

    /* compiled from: GeneratedMessageLite.java */
    /* loaded from: classes.dex */
    public static abstract class a<MessageType extends w<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends a.AbstractC0030a<MessageType, BuilderType> {

        /* renamed from: a, reason: collision with root package name */
        public final MessageType f3236a;

        /* renamed from: b, reason: collision with root package name */
        public MessageType f3237b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f3238c = false;

        public a(MessageType messagetype) {
            this.f3236a = messagetype;
            this.f3237b = (MessageType) messagetype.k(f.NEW_MUTABLE_INSTANCE);
        }

        public static void m(w wVar, w wVar2) {
            z0 z0Var = z0.f3243c;
            z0Var.getClass();
            z0Var.a(wVar.getClass()).a(wVar, wVar2);
        }

        public final Object clone() {
            MessageType messagetype = this.f3236a;
            messagetype.getClass();
            a aVar = (a) messagetype.k(f.NEW_BUILDER);
            MessageType k10 = k();
            aVar.l();
            m(aVar.f3237b, k10);
            return aVar;
        }

        @Override // androidx.datastore.preferences.protobuf.p0
        public final w d() {
            return this.f3236a;
        }

        public final MessageType j() {
            MessageType k10 = k();
            if (k10.b()) {
                return k10;
            }
            throw new UninitializedMessageException();
        }

        public final MessageType k() {
            if (this.f3238c) {
                return this.f3237b;
            }
            MessageType messagetype = this.f3237b;
            messagetype.getClass();
            z0 z0Var = z0.f3243c;
            z0Var.getClass();
            z0Var.a(messagetype.getClass()).b(messagetype);
            this.f3238c = true;
            return this.f3237b;
        }

        public final void l() {
            if (this.f3238c) {
                MessageType messagetype = (MessageType) this.f3237b.k(f.NEW_MUTABLE_INSTANCE);
                m(messagetype, this.f3237b);
                this.f3237b = messagetype;
                this.f3238c = false;
            }
        }
    }

    /* compiled from: GeneratedMessageLite.java */
    /* loaded from: classes.dex */
    public static class b<T extends w<T, ?>> extends androidx.datastore.preferences.protobuf.b<T> {
        public b(T t7) {
        }
    }

    /* compiled from: GeneratedMessageLite.java */
    /* loaded from: classes.dex */
    public static abstract class c<MessageType extends c<MessageType, BuilderType>, BuilderType> extends w<MessageType, BuilderType> implements p0 {
        protected s<d> extensions = s.f3218d;

        @Override // androidx.datastore.preferences.protobuf.w, androidx.datastore.preferences.protobuf.o0
        public final a c() {
            a aVar = (a) k(f.NEW_BUILDER);
            aVar.l();
            a.m(aVar.f3237b, this);
            return aVar;
        }

        @Override // androidx.datastore.preferences.protobuf.w, androidx.datastore.preferences.protobuf.p0
        public final w d() {
            return (w) k(f.GET_DEFAULT_INSTANCE);
        }

        @Override // androidx.datastore.preferences.protobuf.w, androidx.datastore.preferences.protobuf.o0
        public final a g() {
            return (a) k(f.NEW_BUILDER);
        }
    }

    /* compiled from: GeneratedMessageLite.java */
    /* loaded from: classes.dex */
    public static class e<ContainingType extends o0, Type> extends m {
    }

    /* compiled from: GeneratedMessageLite.java */
    /* loaded from: classes.dex */
    public enum f {
        GET_MEMOIZED_IS_INITIALIZED,
        SET_MEMOIZED_IS_INITIALIZED,
        BUILD_MESSAGE_INFO,
        NEW_MUTABLE_INSTANCE,
        NEW_BUILDER,
        GET_DEFAULT_INSTANCE,
        GET_PARSER
    }

    public static <T extends w<?, ?>> T l(Class<T> cls) {
        w<?, ?> wVar = defaultInstanceMap.get(cls);
        if (wVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                wVar = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (wVar == null) {
            w wVar2 = (w) m1.a(cls);
            wVar2.getClass();
            wVar = (T) wVar2.k(f.GET_DEFAULT_INSTANCE);
            if (wVar != null) {
                defaultInstanceMap.put(cls, wVar);
            } else {
                throw new IllegalStateException();
            }
        }
        return (T) wVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object m(Method method, Object obj, Object... objArr) {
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

    public static <T extends w<T, ?>> T n(T t7, i iVar, o oVar) {
        T t10 = (T) t7.k(f.NEW_MUTABLE_INSTANCE);
        try {
            z0 z0Var = z0.f3243c;
            z0Var.getClass();
            d1 a10 = z0Var.a(t10.getClass());
            j jVar = iVar.f3147d;
            if (jVar == null) {
                jVar = new j(iVar);
            }
            a10.g(t10, jVar, oVar);
            a10.b(t10);
            return t10;
        } catch (IOException e10) {
            if (e10.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e10.getCause());
            }
            throw new InvalidProtocolBufferException(e10.getMessage());
        } catch (RuntimeException e11) {
            if (e11.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e11.getCause());
            }
            throw e11;
        }
    }

    public static <T extends w<?, ?>> void o(Class<T> cls, T t7) {
        defaultInstanceMap.put(cls, t7);
    }

    @Override // androidx.datastore.preferences.protobuf.a
    final int a() {
        return this.memoizedSerializedSize;
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public final boolean b() {
        byte byteValue = ((Byte) k(f.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        z0 z0Var = z0.f3243c;
        z0Var.getClass();
        boolean c10 = z0Var.a(getClass()).c(this);
        k(f.SET_MEMOIZED_IS_INITIALIZED);
        return c10;
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public a c() {
        a aVar = (a) k(f.NEW_BUILDER);
        aVar.l();
        a.m(aVar.f3237b, this);
        return aVar;
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public w d() {
        return (w) k(f.GET_DEFAULT_INSTANCE);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!((w) k(f.GET_DEFAULT_INSTANCE)).getClass().isInstance(obj)) {
            return false;
        }
        z0 z0Var = z0.f3243c;
        z0Var.getClass();
        return z0Var.a(getClass()).d(this, (w) obj);
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public final int f() {
        if (this.memoizedSerializedSize == -1) {
            z0 z0Var = z0.f3243c;
            z0Var.getClass();
            this.memoizedSerializedSize = z0Var.a(getClass()).e(this);
        }
        return this.memoizedSerializedSize;
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public a g() {
        return (a) k(f.NEW_BUILDER);
    }

    public final int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        z0 z0Var = z0.f3243c;
        z0Var.getClass();
        int f10 = z0Var.a(getClass()).f(this);
        this.memoizedHashCode = f10;
        return f10;
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public final void i(CodedOutputStream codedOutputStream) {
        z0 z0Var = z0.f3243c;
        z0Var.getClass();
        d1 a10 = z0Var.a(getClass());
        k kVar = codedOutputStream.f3069b;
        if (kVar == null) {
            kVar = new k(codedOutputStream);
        }
        a10.h(this, kVar);
    }

    @Override // androidx.datastore.preferences.protobuf.a
    final void j(int i10) {
        this.memoizedSerializedSize = i10;
    }

    public abstract Object k(f fVar);

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(obj);
        q0.c(this, sb2, 0);
        return sb2.toString();
    }

    /* compiled from: GeneratedMessageLite.java */
    /* loaded from: classes.dex */
    public static final class d implements s.b<d> {
        @Override // androidx.datastore.preferences.protobuf.s.b
        public final q1 c() {
            throw null;
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            ((d) obj).getClass();
            return 0;
        }

        @Override // androidx.datastore.preferences.protobuf.s.b
        public final a k(o0.a aVar, o0 o0Var) {
            a aVar2 = (a) aVar;
            aVar2.l();
            a.m(aVar2.f3237b, (w) o0Var);
            return aVar2;
        }

        @Override // androidx.datastore.preferences.protobuf.s.b
        public final void a() {
        }

        @Override // androidx.datastore.preferences.protobuf.s.b
        public final void b() {
        }

        @Override // androidx.datastore.preferences.protobuf.s.b
        public final void f() {
        }

        @Override // androidx.datastore.preferences.protobuf.s.b
        public final void getNumber() {
        }
    }
}
