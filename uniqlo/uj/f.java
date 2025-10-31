package uj;

import com.uniqlo.sg.catalogue.R;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: NotificationSettingMenu.kt */
/* loaded from: classes2.dex */
public final class f {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ f[] $VALUES;

    @NotNull
    public static final a Companion;
    private static final int ENUM_SIZE;
    public static final f MESSAGE = new f("MESSAGE", 0, R.string.text_app_message, R.string.text_app_push_notification_settings_description_01, 2);
    public static final f NEWS = new f("NEWS", 1, R.string.text_app_news, R.string.text_app_push_notification_settings_description_02, 1);
    public static final f ORDER_STATUS = new f("ORDER_STATUS", 2, R.string.text_app_orders, R.string.text_app_push_notification_settings_description_03, 4);
    private final int deliverySegmentId;
    private final int subTitle;
    private final int title;

    /* compiled from: NotificationSettingMenu.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        @NotNull
        public static f a(int i10) {
            f fVar = f.MESSAGE;
            if (i10 != fVar.getDeliverySegmentId()) {
                f fVar2 = f.NEWS;
                if (i10 != fVar2.getDeliverySegmentId()) {
                    fVar2 = f.ORDER_STATUS;
                    if (i10 != fVar2.getDeliverySegmentId()) {
                        return fVar;
                    }
                }
                return fVar2;
            }
            return fVar;
        }
    }

    private static final /* synthetic */ f[] $values() {
        return new f[]{MESSAGE, NEWS, ORDER_STATUS};
    }

    static {
        f[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
        ENUM_SIZE = values().length;
    }

    private f(String str, int i10, int i11, int i12, int i13) {
        this.title = i11;
        this.subTitle = i12;
        this.deliverySegmentId = i13;
    }

    @NotNull
    public static fs.a<f> getEntries() {
        return $ENTRIES;
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) $VALUES.clone();
    }

    public final int getDeliverySegmentId() {
        return this.deliverySegmentId;
    }

    public final int getSubTitle() {
        return this.subTitle;
    }

    public final int getTitle() {
        return this.title;
    }

    public final boolean isLast() {
        if (ordinal() == ENUM_SIZE - 1) {
            return true;
        }
        return false;
    }
}
