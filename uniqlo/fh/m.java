package fh;

/* compiled from: SessionEvent.kt */
/* loaded from: classes2.dex */
public enum m implements lf.g {
    EVENT_TYPE_UNKNOWN(0),
    SESSION_START(1);

    private final int number;

    m(int i10) {
        this.number = i10;
    }

    @Override // lf.g
    public int getNumber() {
        return this.number;
    }
}
