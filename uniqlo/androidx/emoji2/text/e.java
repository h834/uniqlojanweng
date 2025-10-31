package androidx.emoji2.text;

import androidx.annotation.NonNull;
import androidx.emoji2.text.d;
import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: EmojiCompatInitializer.java */
/* loaded from: classes.dex */
public final class e extends d.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d.h f3267a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ThreadPoolExecutor f3268b;

    public e(d.h hVar, ThreadPoolExecutor threadPoolExecutor) {
        this.f3267a = hVar;
        this.f3268b = threadPoolExecutor;
    }

    @Override // androidx.emoji2.text.d.h
    public final void a(Throwable th2) {
        ThreadPoolExecutor threadPoolExecutor = this.f3268b;
        try {
            this.f3267a.a(th2);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // androidx.emoji2.text.d.h
    public final void b(@NonNull h hVar) {
        ThreadPoolExecutor threadPoolExecutor = this.f3268b;
        try {
            this.f3267a.b(hVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
