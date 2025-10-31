package lj;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;

/* compiled from: GlideRequests.java */
/* loaded from: classes2.dex */
public final class w extends com.bumptech.glide.j {
    public w(@NonNull com.bumptech.glide.c cVar, @NonNull a7.h hVar, @NonNull a7.m mVar, @NonNull Context context) {
        super(cVar, hVar, mVar, context);
    }

    @Override // com.bumptech.glide.j
    @NonNull
    public final com.bumptech.glide.i l(@NonNull Class cls) {
        return new v(this.f7900a, this, cls, this.f7901b);
    }

    @Override // com.bumptech.glide.j
    @NonNull
    public final com.bumptech.glide.i n() {
        return (v) super.n();
    }

    @Override // com.bumptech.glide.j
    @NonNull
    public final com.bumptech.glide.i q(r6.g gVar) {
        return (v) super.q(gVar);
    }

    @Override // com.bumptech.glide.j
    public final void t(@NonNull d7.e eVar) {
        if (eVar instanceof u) {
            super.t(eVar);
        } else {
            super.t(new u().b(eVar));
        }
    }

    @NonNull
    public final synchronized void v(@NonNull d7.e eVar) {
        synchronized (this) {
            synchronized (this) {
                this.f7910s = this.f7910s.b(eVar);
            }
        }
    }

    @Override // com.bumptech.glide.j
    @NonNull
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public final v<Bitmap> m() {
        return (v) super.m();
    }

    @Override // com.bumptech.glide.j
    @NonNull
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public final v<Drawable> p(String str) {
        return (v) super.p(str);
    }
}
