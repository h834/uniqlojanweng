package androidx.media3.decoder;

import a2.l;
import g2.a;
import g2.c;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public class DecoderInputBuffer extends a {

    /* renamed from: c, reason: collision with root package name */
    public ByteBuffer f4390c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f4391d;

    /* renamed from: e, reason: collision with root package name */
    public long f4392e;

    /* renamed from: f, reason: collision with root package name */
    public ByteBuffer f4393f;

    /* renamed from: i, reason: collision with root package name */
    public final int f4394i;

    /* renamed from: b, reason: collision with root package name */
    public final c f4389b = new c();

    /* renamed from: p, reason: collision with root package name */
    public final int f4395p = 0;

    /* loaded from: classes.dex */
    public static final class InsufficientCapacityException extends IllegalStateException {
        public InsufficientCapacityException(int i10, int i11) {
            super("Buffer too small (" + i10 + " < " + i11 + ")");
        }
    }

    static {
        l.a("media3.decoder");
    }

    public DecoderInputBuffer(int i10) {
        this.f4394i = i10;
    }

    public void n() {
        this.f14546a = 0;
        ByteBuffer byteBuffer = this.f4390c;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f4393f;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f4391d = false;
    }

    public final ByteBuffer o(int i10) {
        int capacity;
        int i11 = this.f4394i;
        if (i11 == 1) {
            return ByteBuffer.allocate(i10);
        }
        if (i11 == 2) {
            return ByteBuffer.allocateDirect(i10);
        }
        ByteBuffer byteBuffer = this.f4390c;
        if (byteBuffer == null) {
            capacity = 0;
        } else {
            capacity = byteBuffer.capacity();
        }
        throw new InsufficientCapacityException(capacity, i10);
    }

    public final void p(int i10) {
        int i11 = i10 + this.f4395p;
        ByteBuffer byteBuffer = this.f4390c;
        if (byteBuffer == null) {
            this.f4390c = o(i11);
            return;
        }
        int capacity = byteBuffer.capacity();
        int position = byteBuffer.position();
        int i12 = i11 + position;
        if (capacity >= i12) {
            this.f4390c = byteBuffer;
            return;
        }
        ByteBuffer o10 = o(i12);
        o10.order(byteBuffer.order());
        if (position > 0) {
            byteBuffer.flip();
            o10.put(byteBuffer);
        }
        this.f4390c = o10;
    }

    public final void q() {
        ByteBuffer byteBuffer = this.f4390c;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f4393f;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }
}
