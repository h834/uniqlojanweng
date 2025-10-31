package j2;

import androidx.media3.common.audio.AudioProcessor;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: BaseAudioProcessor.java */
/* loaded from: classes.dex */
public abstract class h implements AudioProcessor {

    /* renamed from: b, reason: collision with root package name */
    public AudioProcessor.a f17706b;

    /* renamed from: c, reason: collision with root package name */
    public AudioProcessor.a f17707c;

    /* renamed from: d, reason: collision with root package name */
    public AudioProcessor.a f17708d;

    /* renamed from: e, reason: collision with root package name */
    public AudioProcessor.a f17709e;

    /* renamed from: f, reason: collision with root package name */
    public ByteBuffer f17710f;

    /* renamed from: g, reason: collision with root package name */
    public ByteBuffer f17711g;
    public boolean h;

    public h() {
        ByteBuffer byteBuffer = AudioProcessor.f3900a;
        this.f17710f = byteBuffer;
        this.f17711g = byteBuffer;
        AudioProcessor.a aVar = AudioProcessor.a.f3901e;
        this.f17708d = aVar;
        this.f17709e = aVar;
        this.f17706b = aVar;
        this.f17707c = aVar;
    }

    public abstract AudioProcessor.a a(AudioProcessor.a aVar);

    @Override // androidx.media3.common.audio.AudioProcessor
    public boolean c() {
        if (this.h && this.f17711g == AudioProcessor.f3900a) {
            return true;
        }
        return false;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public ByteBuffer d() {
        ByteBuffer byteBuffer = this.f17711g;
        this.f17711g = AudioProcessor.f3900a;
        return byteBuffer;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void f() {
        this.h = true;
        h();
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void flush() {
        this.f17711g = AudioProcessor.f3900a;
        this.h = false;
        this.f17706b = this.f17708d;
        this.f17707c = this.f17709e;
        b();
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final AudioProcessor.a g(AudioProcessor.a aVar) {
        this.f17708d = aVar;
        this.f17709e = a(aVar);
        if (isActive()) {
            return this.f17709e;
        }
        return AudioProcessor.a.f3901e;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public boolean isActive() {
        if (this.f17709e != AudioProcessor.a.f3901e) {
            return true;
        }
        return false;
    }

    public final ByteBuffer j(int i10) {
        if (this.f17710f.capacity() < i10) {
            this.f17710f = ByteBuffer.allocateDirect(i10).order(ByteOrder.nativeOrder());
        } else {
            this.f17710f.clear();
        }
        ByteBuffer byteBuffer = this.f17710f;
        this.f17711g = byteBuffer;
        return byteBuffer;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void reset() {
        flush();
        this.f17710f = AudioProcessor.f3900a;
        AudioProcessor.a aVar = AudioProcessor.a.f3901e;
        this.f17708d = aVar;
        this.f17709e = aVar;
        this.f17706b = aVar;
        this.f17707c = aVar;
        i();
    }

    public void b() {
    }

    public void h() {
    }

    public void i() {
    }
}
