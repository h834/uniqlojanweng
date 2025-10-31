package l6;

import androidx.annotation.NonNull;
import java.util.HashMap;
import l6.e;

/* compiled from: DataRewinderRegistry.java */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: b, reason: collision with root package name */
    public static final a f22203b = new a();

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f22204a = new HashMap();

    /* compiled from: DataRewinderRegistry.java */
    /* loaded from: classes.dex */
    public class a implements e.a<Object> {
        @Override // l6.e.a
        @NonNull
        public final Class<Object> a() {
            throw new UnsupportedOperationException("Not implemented");
        }

        @Override // l6.e.a
        @NonNull
        public final e<Object> b(@NonNull Object obj) {
            return new b(obj);
        }
    }

    /* compiled from: DataRewinderRegistry.java */
    /* loaded from: classes.dex */
    public static final class b implements e<Object> {

        /* renamed from: a, reason: collision with root package name */
        public final Object f22205a;

        public b(@NonNull Object obj) {
            this.f22205a = obj;
        }

        @Override // l6.e
        @NonNull
        public final Object a() {
            return this.f22205a;
        }

        @Override // l6.e
        public final void b() {
        }
    }
}
