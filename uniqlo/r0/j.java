package r0;

import android.os.LocaleList;
import java.util.Locale;

/* compiled from: LocaleListPlatformWrapper.java */
/* loaded from: classes.dex */
public final class j implements i {

    /* renamed from: a, reason: collision with root package name */
    public final LocaleList f28964a;

    public j(Object obj) {
        this.f28964a = (LocaleList) obj;
    }

    @Override // r0.i
    public final String a() {
        return this.f28964a.toLanguageTags();
    }

    @Override // r0.i
    public final Object b() {
        return this.f28964a;
    }

    public final boolean equals(Object obj) {
        return this.f28964a.equals(((i) obj).b());
    }

    @Override // r0.i
    public final Locale get(int i10) {
        return this.f28964a.get(i10);
    }

    public final int hashCode() {
        return this.f28964a.hashCode();
    }

    @Override // r0.i
    public final boolean isEmpty() {
        return this.f28964a.isEmpty();
    }

    @Override // r0.i
    public final int size() {
        return this.f28964a.size();
    }

    public final String toString() {
        return this.f28964a.toString();
    }
}
