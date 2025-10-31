package m1;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import m1.e;
import ms.j;
import org.jetbrains.annotations.NotNull;
import zr.z;

/* compiled from: Preferences.kt */
/* loaded from: classes.dex */
public final class a extends e {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Map<e.a<?>, Object> f23034a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final AtomicBoolean f23035b;

    /* compiled from: Preferences.kt */
    /* renamed from: m1.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0306a extends j implements Function1<Map.Entry<e.a<?>, Object>, CharSequence> {

        /* renamed from: a, reason: collision with root package name */
        public static final C0306a f23036a = new C0306a();

        public C0306a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final CharSequence invoke(Map.Entry<e.a<?>, Object> entry) {
            Map.Entry<e.a<?>, Object> entry2 = entry;
            Intrinsics.checkNotNullParameter(entry2, "entry");
            return "  " + entry2.getKey().f23042a + " = " + entry2.getValue();
        }
    }

    public a() {
        this(false, 3);
    }

    @Override // m1.e
    @NotNull
    public final Map<e.a<?>, Object> a() {
        Map<e.a<?>, Object> unmodifiableMap = Collections.unmodifiableMap(this.f23034a);
        Intrinsics.checkNotNullExpressionValue(unmodifiableMap, "unmodifiableMap(preferencesMap)");
        return unmodifiableMap;
    }

    @Override // m1.e
    public final <T> T b(@NotNull e.a<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (T) this.f23034a.get(key);
    }

    public final void c() {
        if (!this.f23035b.get()) {
        } else {
            throw new IllegalStateException("Do mutate preferences once returned to DataStore.".toString());
        }
    }

    public final void d(@NotNull e.a<?> key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        c();
        Map<e.a<?>, Object> map = this.f23034a;
        if (obj == null) {
            Intrinsics.checkNotNullParameter(key, "key");
            c();
            map.remove(key);
        } else {
            if (obj instanceof Set) {
                Set unmodifiableSet = Collections.unmodifiableSet(z.R((Iterable) obj));
                Intrinsics.checkNotNullExpressionValue(unmodifiableSet, "unmodifiableSet(value.toSet())");
                map.put(key, unmodifiableSet);
                return;
            }
            map.put(key, obj);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return Intrinsics.a(this.f23034a, ((a) obj).f23034a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f23034a.hashCode();
    }

    @NotNull
    public final String toString() {
        return z.z(this.f23034a.entrySet(), ",\n", "{\n", "\n}", C0306a.f23036a, 24);
    }

    public /* synthetic */ a(boolean z10, int i10) {
        this((i10 & 1) != 0 ? new LinkedHashMap() : null, (i10 & 2) != 0 ? true : z10);
    }

    public a(@NotNull Map<e.a<?>, Object> preferencesMap, boolean z10) {
        Intrinsics.checkNotNullParameter(preferencesMap, "preferencesMap");
        this.f23034a = preferencesMap;
        this.f23035b = new AtomicBoolean(z10);
    }
}
