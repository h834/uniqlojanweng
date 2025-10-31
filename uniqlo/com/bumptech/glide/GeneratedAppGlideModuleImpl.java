package com.bumptech.glide;

import a7.l;
import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import com.uniqlo.ja.catalogue.ext.GlideModule;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class GeneratedAppGlideModuleImpl extends GeneratedAppGlideModule {

    /* renamed from: a, reason: collision with root package name */
    public final GlideModule f7852a = new GlideModule();

    public GeneratedAppGlideModuleImpl(Context context) {
        if (Log.isLoggable("Glide", 3)) {
            Log.d("Glide", "Discovered AppGlideModule from annotation: com.uniqlo.ja.catalogue.ext.GlideModule");
        }
    }

    @Override // b7.a, b7.b
    public final void a(@NonNull Context context, @NonNull d dVar) {
        this.f7852a.a(context, dVar);
    }

    @Override // b7.d, b7.f
    public final void b() {
        this.f7852a.getClass();
    }

    @Override // b7.a
    public final void c() {
        this.f7852a.getClass();
    }

    @Override // com.bumptech.glide.GeneratedAppGlideModule
    @NonNull
    public final Set<Class<?>> d() {
        return Collections.emptySet();
    }

    @Override // com.bumptech.glide.GeneratedAppGlideModule
    @NonNull
    public final l.b e() {
        return new a();
    }
}
