package kl;

import com.fastretailing.data.message.entity.Message;
import com.fastretailing.data.message.entity.MessageDeliveryIdType;
import com.fastretailing.data.message.entity.MessageItem;
import com.fastretailing.data.message.entity.MessageType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.x;
import zr.b0;
import zr.q;

/* compiled from: MessageMapper.kt */
/* loaded from: classes2.dex */
public final class n implements x<ll.b, Message> {

    /* compiled from: MessageMapper.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f21460a;

        /* renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f21461b;

        static {
            int[] iArr = new int[MessageType.values().length];
            try {
                iArr[MessageType.DELIVERY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MessageType.MEMBERSHIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MessageType.PURCHASE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MessageType.EVENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MessageType.RECOMMEND.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f21460a = iArr;
            int[] iArr2 = new int[MessageDeliveryIdType.values().length];
            try {
                iArr2[MessageDeliveryIdType.TIMER.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[MessageDeliveryIdType.IMMEDIATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[MessageDeliveryIdType.ORDER_STATUS.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            f21461b = iArr2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009a  */
    @Override // w7.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ll.b a(Message message) {
        int i10;
        ll.f fVar;
        ll.f fVar2;
        MessageDeliveryIdType deliveryIdType;
        int i11;
        ll.c cVar;
        ll.c cVar2;
        Integer deliverySegment;
        int i12;
        Message entity = message;
        Intrinsics.checkNotNullParameter(entity, "entity");
        String lastMessageId = entity.getResult().getLastMessageId();
        int lastTimestamp = entity.getResult().getLastTimestamp();
        List<MessageItem> items = entity.getResult().getItems();
        if (items == null) {
            items = b0.f39229a;
        }
        List<MessageItem> list = items;
        ArrayList arrayList = new ArrayList(q.i(list));
        for (Iterator it = list.iterator(); it.hasNext(); it = it) {
            MessageItem messageItem = (MessageItem) it.next();
            String id2 = messageItem.getId();
            String title = messageItem.getTitle();
            String body = messageItem.getBody();
            String sender = messageItem.getSender();
            String transition = messageItem.getTransition();
            String iconUrl = messageItem.getIconUrl();
            Long deliveryDatetime = messageItem.getDeliveryDatetime();
            MessageType type = messageItem.getType();
            if (type == null) {
                i10 = -1;
            } else {
                i10 = a.f21460a[type.ordinal()];
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            if (i10 != 5) {
                                fVar2 = null;
                                Long deliveryId = messageItem.getDeliveryId();
                                deliveryIdType = messageItem.getDeliveryIdType();
                                if (deliveryIdType != null) {
                                    i11 = -1;
                                } else {
                                    i11 = a.f21461b[deliveryIdType.ordinal()];
                                }
                                if (i11 == 1) {
                                    if (i11 != 2) {
                                        if (i11 != 3) {
                                            cVar2 = null;
                                            deliverySegment = messageItem.getDeliverySegment();
                                            if (deliverySegment != null) {
                                                i12 = deliverySegment.intValue();
                                            } else {
                                                i12 = 1;
                                            }
                                            arrayList.add(new ll.d(id2, title, body, sender, transition, iconUrl, deliveryDatetime, fVar2, deliveryId, cVar2, i12, messageItem.getImageUrl(), false));
                                        } else {
                                            cVar = ll.c.ORDER_STATUS;
                                        }
                                    } else {
                                        cVar = ll.c.IMMEDIATE;
                                    }
                                } else {
                                    cVar = ll.c.TIMER;
                                }
                                cVar2 = cVar;
                                deliverySegment = messageItem.getDeliverySegment();
                                if (deliverySegment != null) {
                                }
                                arrayList.add(new ll.d(id2, title, body, sender, transition, iconUrl, deliveryDatetime, fVar2, deliveryId, cVar2, i12, messageItem.getImageUrl(), false));
                            } else {
                                fVar = ll.f.RECOMMEND;
                            }
                        } else {
                            fVar = ll.f.EVENT;
                        }
                    } else {
                        fVar = ll.f.PURCHASE;
                    }
                } else {
                    fVar = ll.f.MEMBERSHIP;
                }
            } else {
                fVar = ll.f.DELIVERY;
            }
            fVar2 = fVar;
            Long deliveryId2 = messageItem.getDeliveryId();
            deliveryIdType = messageItem.getDeliveryIdType();
            if (deliveryIdType != null) {
            }
            if (i11 == 1) {
            }
            cVar2 = cVar;
            deliverySegment = messageItem.getDeliverySegment();
            if (deliverySegment != null) {
            }
            arrayList.add(new ll.d(id2, title, body, sender, transition, iconUrl, deliveryDatetime, fVar2, deliveryId2, cVar2, i12, messageItem.getImageUrl(), false));
        }
        return new ll.b(lastTimestamp, lastMessageId, arrayList);
    }

    @Override // w7.x
    @NotNull
    public final List<ll.b> b(@NotNull List<? extends Message> list) {
        throw a0.a.p(list, "entities", "undefined");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        Message entity = (Message) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        throw new UnsupportedOperationException("undefined");
    }
}
