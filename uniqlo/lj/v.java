package lj;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: GlideRequest.java */
/* loaded from: classes2.dex */
public final class v<TranscodeType> extends com.bumptech.glide.i<TranscodeType> {
    public v(@NonNull com.bumptech.glide.c cVar, @NonNull com.bumptech.glide.j jVar, @NonNull Class<TranscodeType> cls, @NonNull Context context) {
        super(cVar, jVar, cls, context);
    }

    @Override // d7.a
    @NonNull
    public final d7.a D(@NonNull u6.i iVar) {
        return (v) B(iVar, true);
    }

    @Override // d7.a
    @NonNull
    public final d7.a F() {
        return (v) super.F();
    }

    @Override // com.bumptech.glide.i
    @NonNull
    public final com.bumptech.glide.i G(d7.d dVar) {
        super.G(dVar);
        return this;
    }

    @Override // com.bumptech.glide.i
    @NonNull
    /* renamed from: H */
    public final com.bumptech.glide.i b(@NonNull d7.a aVar) {
        return (v) super.b(aVar);
    }

    @Override // com.bumptech.glide.i
    /* renamed from: I */
    public final com.bumptech.glide.i clone() {
        return (v) super.clone();
    }

    @Override // com.bumptech.glide.i
    @NonNull
    public final com.bumptech.glide.i M(Object obj) {
        this.N = obj;
        this.P = true;
        return this;
    }

    @Override // com.bumptech.glide.i
    @NonNull
    public final com.bumptech.glide.i N(String str) {
        this.N = str;
        this.P = true;
        return this;
    }

    @Override // d7.a
    @NonNull
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public final v<TranscodeType> i(int i10) {
        return (v) super.i(i10);
    }

    @Override // d7.a
    @NonNull
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final v<TranscodeType> j(Drawable drawable) {
        return (v) super.j(drawable);
    }

    @NonNull
    public final v<TranscodeType> R(Integer num) {
        PackageInfo packageInfo;
        String uuid;
        this.N = num;
        this.P = true;
        ConcurrentHashMap concurrentHashMap = g7.b.f14650a;
        Context context = this.I;
        String packageName = context.getPackageName();
        ConcurrentHashMap concurrentHashMap2 = g7.b.f14650a;
        k6.e eVar = (k6.e) concurrentHashMap2.get(packageName);
        if (eVar == null) {
            try {
                packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException e10) {
                Log.e("AppVersionSignature", "Cannot resolve info for" + context.getPackageName(), e10);
                packageInfo = null;
            }
            if (packageInfo != null) {
                uuid = String.valueOf(packageInfo.versionCode);
            } else {
                uuid = UUID.randomUUID().toString();
            }
            g7.d dVar = new g7.d(uuid);
            eVar = (k6.e) concurrentHashMap2.putIfAbsent(packageName, dVar);
            if (eVar == null) {
                eVar = dVar;
            }
        }
        return (v) b(new d7.e().y(new g7.a(context.getResources().getConfiguration().uiMode & 48, eVar)));
    }

    @Override // d7.a
    @NonNull
    /* renamed from: S, reason: merged with bridge method [inline-methods] */
    public final v n() {
        return (v) super.n();
    }

    @Override // d7.a
    @NonNull
    /* renamed from: T, reason: merged with bridge method [inline-methods] */
    public final v<TranscodeType> t(int i10) {
        return (v) super.t(i10);
    }

    @Override // d7.a
    @NonNull
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public final v<TranscodeType> u(Drawable drawable) {
        return (v) super.u(drawable);
    }

    @Override // d7.a
    @NonNull
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public final v<TranscodeType> v(@NonNull com.bumptech.glide.h hVar) {
        return (v) super.v(hVar);
    }

    @Override // com.bumptech.glide.i, d7.a
    @NonNull
    public final d7.a b(@NonNull d7.a aVar) {
        return (v) super.b(aVar);
    }

    @Override // com.bumptech.glide.i, d7.a
    /* renamed from: clone */
    public final Object d() {
        return (v) super.clone();
    }

    @Override // com.bumptech.glide.i, d7.a
    public final d7.a d() {
        return (v) super.clone();
    }

    @Override // d7.a
    @NonNull
    public final d7.a e(@NonNull Class cls) {
        return (v) super.e(cls);
    }

    @Override // d7.a
    @NonNull
    public final d7.a f(@NonNull n6.l lVar) {
        return (v) super.f(lVar);
    }

    @Override // d7.a
    @NonNull
    public final d7.a g(@NonNull u6.j jVar) {
        return (v) super.g(jVar);
    }

    @Override // d7.a
    @NonNull
    public final d7.a k(@NonNull k6.b bVar) {
        return (v) super.k(bVar);
    }

    @Override // d7.a
    @NonNull
    public final d7.a o() {
        return (v) super.o();
    }

    @Override // d7.a
    @NonNull
    public final d7.a p() {
        return (v) super.p();
    }

    @Override // d7.a
    @NonNull
    public final d7.a q() {
        return (v) super.q();
    }

    @Override // d7.a
    @NonNull
    public final d7.a s(int i10, int i11) {
        return (v) super.s(i10, i11);
    }

    @Override // d7.a
    @NonNull
    public final d7.a x(@NonNull k6.f fVar, @NonNull Object obj) {
        return (v) super.x(fVar, obj);
    }

    @Override // d7.a
    @NonNull
    public final d7.a y(@NonNull k6.e eVar) {
        return (v) super.y(eVar);
    }

    @Override // d7.a
    @NonNull
    public final d7.a z(boolean z10) {
        return (v) super.z(true);
    }
}
