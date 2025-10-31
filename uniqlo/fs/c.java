package fs;

import java.io.Serializable;
import java.lang.Enum;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.c;

/* compiled from: EnumEntries.kt */
/* loaded from: classes2.dex */
public final class c<T extends Enum<T>> extends zr.c<T> implements a<T>, Serializable {

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final T[] f14478b;

    public c(@NotNull T[] entries) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        this.f14478b = entries;
    }

    @Override // zr.a
    public final int a() {
        return this.f14478b.length;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    @Override // zr.a, java.util.Collection, java.util.List
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean contains(Object obj) {
        T t7;
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum element = (Enum) obj;
        Intrinsics.checkNotNullParameter(element, "element");
        int ordinal = element.ordinal();
        T[] tArr = this.f14478b;
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        if (ordinal >= 0) {
            Intrinsics.checkNotNullParameter(tArr, "<this>");
            if (ordinal <= tArr.length - 1) {
                t7 = tArr[ordinal];
                if (t7 == element) {
                    return false;
                }
                return true;
            }
        }
        t7 = null;
        if (t7 == element) {
        }
    }

    @Override // zr.c, java.util.List
    public final Object get(int i10) {
        c.a aVar = zr.c.f39230a;
        T[] tArr = this.f14478b;
        int length = tArr.length;
        aVar.getClass();
        c.a.a(i10, length);
        return tArr[i10];
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    @Override // zr.c, java.util.List
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int indexOf(Object obj) {
        T t7;
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum element = (Enum) obj;
        Intrinsics.checkNotNullParameter(element, "element");
        int ordinal = element.ordinal();
        T[] tArr = this.f14478b;
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        if (ordinal >= 0) {
            Intrinsics.checkNotNullParameter(tArr, "<this>");
            if (ordinal <= tArr.length - 1) {
                t7 = tArr[ordinal];
                if (t7 == element) {
                    return -1;
                }
                return ordinal;
            }
        }
        t7 = null;
        if (t7 == element) {
        }
    }

    @Override // zr.c, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum element = (Enum) obj;
        Intrinsics.checkNotNullParameter(element, "element");
        return indexOf(element);
    }
}
