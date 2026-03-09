/****************************************************************************
** Meta object code from reading C++ file 'widget.h'
**
** Created by: The Qt Meta Object Compiler version 67 (Qt 5.9.0)
**
** WARNING! All changes made in this file will be lost!
*****************************************************************************/

#include "../../sp200_hight_speed/sp200_hight_speed/widget.h"
#include <QtCore/qbytearray.h>
#include <QtCore/qmetatype.h>
#if !defined(Q_MOC_OUTPUT_REVISION)
#error "The header file 'widget.h' doesn't include <QObject>."
#elif Q_MOC_OUTPUT_REVISION != 67
#error "This file was generated using the moc from 5.9.0. It"
#error "cannot be used with the include files from this version of Qt."
#error "(The moc has changed too much.)"
#endif

QT_BEGIN_MOC_NAMESPACE
QT_WARNING_PUSH
QT_WARNING_DISABLE_DEPRECATED
struct qt_meta_stringdata_Widget_t {
    QByteArrayData data[46];
    char stringdata0[680];
};
#define QT_MOC_LITERAL(idx, ofs, len) \
    Q_STATIC_BYTE_ARRAY_DATA_HEADER_INITIALIZER_WITH_OFFSET(len, \
    qptrdiff(offsetof(qt_meta_stringdata_Widget_t, stringdata0) + ofs \
        - idx * sizeof(QByteArrayData)) \
    )
static const qt_meta_stringdata_Widget_t qt_meta_stringdata_Widget = {
    {
QT_MOC_LITERAL(0, 0, 6), // "Widget"
QT_MOC_LITERAL(1, 7, 20), // "connectSerial_signal"
QT_MOC_LITERAL(2, 28, 0), // ""
QT_MOC_LITERAL(3, 29, 10), // "serialPort"
QT_MOC_LITERAL(4, 40, 4), // "baud"
QT_MOC_LITERAL(5, 45, 8), // "DataBits"
QT_MOC_LITERAL(6, 54, 6), // "Parity"
QT_MOC_LITERAL(7, 61, 8), // "StopBits"
QT_MOC_LITERAL(8, 70, 4), // "flag"
QT_MOC_LITERAL(9, 75, 18), // "setDataMode_signal"
QT_MOC_LITERAL(10, 94, 6), // "status"
QT_MOC_LITERAL(11, 101, 17), // "sendSerial_signal"
QT_MOC_LITERAL(12, 119, 3), // "cmd"
QT_MOC_LITERAL(13, 123, 17), // "updatePlot_signal"
QT_MOC_LITERAL(14, 141, 19), // "sendSaveFile_signal"
QT_MOC_LITERAL(15, 161, 4), // "path"
QT_MOC_LITERAL(16, 166, 7), // "msgList"
QT_MOC_LITERAL(17, 174, 22), // "on_portScanBtn_clicked"
QT_MOC_LITERAL(18, 197, 22), // "on_openPortBtn_clicked"
QT_MOC_LITERAL(19, 220, 23), // "on_closePortBtn_clicked"
QT_MOC_LITERAL(20, 244, 15), // "sendLinkResSlot"
QT_MOC_LITERAL(21, 260, 3), // "str"
QT_MOC_LITERAL(22, 264, 14), // "ackMainMsgSlot"
QT_MOC_LITERAL(23, 279, 6), // "cmdStr"
QT_MOC_LITERAL(24, 286, 4), // "data"
QT_MOC_LITERAL(25, 291, 17), // "showResultMsgSlot"
QT_MOC_LITERAL(26, 309, 11), // "distanceStr"
QT_MOC_LITERAL(27, 321, 8), // "pointNum"
QT_MOC_LITERAL(28, 330, 13), // "showTimerSlot"
QT_MOC_LITERAL(29, 344, 14), // "dealedDataSlot"
QT_MOC_LITERAL(30, 359, 9), // "crrentTof"
QT_MOC_LITERAL(31, 369, 4), // "mean"
QT_MOC_LITERAL(32, 374, 3), // "std"
QT_MOC_LITERAL(33, 378, 15), // "updateTimerSlot"
QT_MOC_LITERAL(34, 394, 21), // "saveHistDataTimetSlot"
QT_MOC_LITERAL(35, 416, 25), // "on_setBaudRateBtn_clicked"
QT_MOC_LITERAL(36, 442, 26), // "on_frequenceSetBtn_clicked"
QT_MOC_LITERAL(37, 469, 26), // "on_frequenceGetBtn_clicked"
QT_MOC_LITERAL(38, 496, 30), // "on_readSerialNumberBtn_clicked"
QT_MOC_LITERAL(39, 527, 19), // "on_clearBtn_clicked"
QT_MOC_LITERAL(40, 547, 18), // "on_saveBtn_clicked"
QT_MOC_LITERAL(41, 566, 29), // "on_TimingSaveBox_stateChanged"
QT_MOC_LITERAL(42, 596, 4), // "arg1"
QT_MOC_LITERAL(43, 601, 25), // "on_versionReadBtn_clicked"
QT_MOC_LITERAL(44, 627, 24), // "on_setSaveDirBtn_clicked"
QT_MOC_LITERAL(45, 652, 27) // "on_setManualFileBtn_clicked"

    },
    "Widget\0connectSerial_signal\0\0serialPort\0"
    "baud\0DataBits\0Parity\0StopBits\0flag\0"
    "setDataMode_signal\0status\0sendSerial_signal\0"
    "cmd\0updatePlot_signal\0sendSaveFile_signal\0"
    "path\0msgList\0on_portScanBtn_clicked\0"
    "on_openPortBtn_clicked\0on_closePortBtn_clicked\0"
    "sendLinkResSlot\0str\0ackMainMsgSlot\0"
    "cmdStr\0data\0showResultMsgSlot\0distanceStr\0"
    "pointNum\0showTimerSlot\0dealedDataSlot\0"
    "crrentTof\0mean\0std\0updateTimerSlot\0"
    "saveHistDataTimetSlot\0on_setBaudRateBtn_clicked\0"
    "on_frequenceSetBtn_clicked\0"
    "on_frequenceGetBtn_clicked\0"
    "on_readSerialNumberBtn_clicked\0"
    "on_clearBtn_clicked\0on_saveBtn_clicked\0"
    "on_TimingSaveBox_stateChanged\0arg1\0"
    "on_versionReadBtn_clicked\0"
    "on_setSaveDirBtn_clicked\0"
    "on_setManualFileBtn_clicked"
};
#undef QT_MOC_LITERAL

static const uint qt_meta_data_Widget[] = {

 // content:
       7,       // revision
       0,       // classname
       0,    0, // classinfo
      25,   14, // methods
       0,    0, // properties
       0,    0, // enums/sets
       0,    0, // constructors
       0,       // flags
       5,       // signalCount

 // signals: name, argc, parameters, tag, flags
       1,    6,  139,    2, 0x06 /* Public */,
       9,    1,  152,    2, 0x06 /* Public */,
      11,    1,  155,    2, 0x06 /* Public */,
      13,    0,  158,    2, 0x06 /* Public */,
      14,    2,  159,    2, 0x06 /* Public */,

 // slots: name, argc, parameters, tag, flags
      17,    0,  164,    2, 0x08 /* Private */,
      18,    0,  165,    2, 0x08 /* Private */,
      19,    0,  166,    2, 0x08 /* Private */,
      20,    2,  167,    2, 0x08 /* Private */,
      22,    2,  172,    2, 0x08 /* Private */,
      25,    2,  177,    2, 0x08 /* Private */,
      28,    0,  182,    2, 0x08 /* Private */,
      29,    3,  183,    2, 0x08 /* Private */,
      33,    0,  190,    2, 0x08 /* Private */,
      34,    0,  191,    2, 0x08 /* Private */,
      35,    0,  192,    2, 0x08 /* Private */,
      36,    0,  193,    2, 0x08 /* Private */,
      37,    0,  194,    2, 0x08 /* Private */,
      38,    0,  195,    2, 0x08 /* Private */,
      39,    0,  196,    2, 0x08 /* Private */,
      40,    0,  197,    2, 0x08 /* Private */,
      41,    1,  198,    2, 0x08 /* Private */,
      43,    0,  201,    2, 0x08 /* Private */,
      44,    0,  202,    2, 0x08 /* Private */,
      45,    0,  203,    2, 0x08 /* Private */,

 // signals: parameters
    QMetaType::Void, QMetaType::QString, QMetaType::Int, QMetaType::Int, QMetaType::Int, QMetaType::Int, QMetaType::Bool,    3,    4,    5,    6,    7,    8,
    QMetaType::Void, QMetaType::Bool,   10,
    QMetaType::Void, QMetaType::QString,   12,
    QMetaType::Void,
    QMetaType::Void, QMetaType::QString, QMetaType::QStringList,   15,   16,

 // slots: parameters
    QMetaType::Void,
    QMetaType::Void,
    QMetaType::Void,
    QMetaType::Void, QMetaType::QString, QMetaType::Bool,   21,    8,
    QMetaType::Void, QMetaType::QString, QMetaType::QString,   23,   24,
    QMetaType::Void, QMetaType::QStringList, QMetaType::Int,   26,   27,
    QMetaType::Void,
    QMetaType::Void, QMetaType::Int, QMetaType::Float, QMetaType::Float,   30,   31,   32,
    QMetaType::Void,
    QMetaType::Void,
    QMetaType::Void,
    QMetaType::Void,
    QMetaType::Void,
    QMetaType::Void,
    QMetaType::Void,
    QMetaType::Void,
    QMetaType::Void, QMetaType::Int,   42,
    QMetaType::Void,
    QMetaType::Void,
    QMetaType::Void,

       0        // eod
};

void Widget::qt_static_metacall(QObject *_o, QMetaObject::Call _c, int _id, void **_a)
{
    if (_c == QMetaObject::InvokeMetaMethod) {
        Widget *_t = static_cast<Widget *>(_o);
        Q_UNUSED(_t)
        switch (_id) {
        case 0: _t->connectSerial_signal((*reinterpret_cast< QString(*)>(_a[1])),(*reinterpret_cast< int(*)>(_a[2])),(*reinterpret_cast< int(*)>(_a[3])),(*reinterpret_cast< int(*)>(_a[4])),(*reinterpret_cast< int(*)>(_a[5])),(*reinterpret_cast< bool(*)>(_a[6]))); break;
        case 1: _t->setDataMode_signal((*reinterpret_cast< bool(*)>(_a[1]))); break;
        case 2: _t->sendSerial_signal((*reinterpret_cast< QString(*)>(_a[1]))); break;
        case 3: _t->updatePlot_signal(); break;
        case 4: _t->sendSaveFile_signal((*reinterpret_cast< QString(*)>(_a[1])),(*reinterpret_cast< QStringList(*)>(_a[2]))); break;
        case 5: _t->on_portScanBtn_clicked(); break;
        case 6: _t->on_openPortBtn_clicked(); break;
        case 7: _t->on_closePortBtn_clicked(); break;
        case 8: _t->sendLinkResSlot((*reinterpret_cast< QString(*)>(_a[1])),(*reinterpret_cast< bool(*)>(_a[2]))); break;
        case 9: _t->ackMainMsgSlot((*reinterpret_cast< QString(*)>(_a[1])),(*reinterpret_cast< QString(*)>(_a[2]))); break;
        case 10: _t->showResultMsgSlot((*reinterpret_cast< QStringList(*)>(_a[1])),(*reinterpret_cast< int(*)>(_a[2]))); break;
        case 11: _t->showTimerSlot(); break;
        case 12: _t->dealedDataSlot((*reinterpret_cast< int(*)>(_a[1])),(*reinterpret_cast< float(*)>(_a[2])),(*reinterpret_cast< float(*)>(_a[3]))); break;
        case 13: _t->updateTimerSlot(); break;
        case 14: _t->saveHistDataTimetSlot(); break;
        case 15: _t->on_setBaudRateBtn_clicked(); break;
        case 16: _t->on_frequenceSetBtn_clicked(); break;
        case 17: _t->on_frequenceGetBtn_clicked(); break;
        case 18: _t->on_readSerialNumberBtn_clicked(); break;
        case 19: _t->on_clearBtn_clicked(); break;
        case 20: _t->on_saveBtn_clicked(); break;
        case 21: _t->on_TimingSaveBox_stateChanged((*reinterpret_cast< int(*)>(_a[1]))); break;
        case 22: _t->on_versionReadBtn_clicked(); break;
        case 23: _t->on_setSaveDirBtn_clicked(); break;
        case 24: _t->on_setManualFileBtn_clicked(); break;
        default: ;
        }
    } else if (_c == QMetaObject::IndexOfMethod) {
        int *result = reinterpret_cast<int *>(_a[0]);
        void **func = reinterpret_cast<void **>(_a[1]);
        {
            typedef void (Widget::*_t)(QString , int , int , int , int , bool );
            if (*reinterpret_cast<_t *>(func) == static_cast<_t>(&Widget::connectSerial_signal)) {
                *result = 0;
                return;
            }
        }
        {
            typedef void (Widget::*_t)(bool );
            if (*reinterpret_cast<_t *>(func) == static_cast<_t>(&Widget::setDataMode_signal)) {
                *result = 1;
                return;
            }
        }
        {
            typedef void (Widget::*_t)(QString );
            if (*reinterpret_cast<_t *>(func) == static_cast<_t>(&Widget::sendSerial_signal)) {
                *result = 2;
                return;
            }
        }
        {
            typedef void (Widget::*_t)();
            if (*reinterpret_cast<_t *>(func) == static_cast<_t>(&Widget::updatePlot_signal)) {
                *result = 3;
                return;
            }
        }
        {
            typedef void (Widget::*_t)(QString , QStringList );
            if (*reinterpret_cast<_t *>(func) == static_cast<_t>(&Widget::sendSaveFile_signal)) {
                *result = 4;
                return;
            }
        }
    }
}

const QMetaObject Widget::staticMetaObject = {
    { &QWidget::staticMetaObject, qt_meta_stringdata_Widget.data,
      qt_meta_data_Widget,  qt_static_metacall, nullptr, nullptr}
};


const QMetaObject *Widget::metaObject() const
{
    return QObject::d_ptr->metaObject ? QObject::d_ptr->dynamicMetaObject() : &staticMetaObject;
}

void *Widget::qt_metacast(const char *_clname)
{
    if (!_clname) return nullptr;
    if (!strcmp(_clname, qt_meta_stringdata_Widget.stringdata0))
        return static_cast<void*>(const_cast< Widget*>(this));
    return QWidget::qt_metacast(_clname);
}

int Widget::qt_metacall(QMetaObject::Call _c, int _id, void **_a)
{
    _id = QWidget::qt_metacall(_c, _id, _a);
    if (_id < 0)
        return _id;
    if (_c == QMetaObject::InvokeMetaMethod) {
        if (_id < 25)
            qt_static_metacall(this, _c, _id, _a);
        _id -= 25;
    } else if (_c == QMetaObject::RegisterMethodArgumentMetaType) {
        if (_id < 25)
            *reinterpret_cast<int*>(_a[0]) = -1;
        _id -= 25;
    }
    return _id;
}

// SIGNAL 0
void Widget::connectSerial_signal(QString _t1, int _t2, int _t3, int _t4, int _t5, bool _t6)
{
    void *_a[] = { nullptr, const_cast<void*>(reinterpret_cast<const void*>(&_t1)), const_cast<void*>(reinterpret_cast<const void*>(&_t2)), const_cast<void*>(reinterpret_cast<const void*>(&_t3)), const_cast<void*>(reinterpret_cast<const void*>(&_t4)), const_cast<void*>(reinterpret_cast<const void*>(&_t5)), const_cast<void*>(reinterpret_cast<const void*>(&_t6)) };
    QMetaObject::activate(this, &staticMetaObject, 0, _a);
}

// SIGNAL 1
void Widget::setDataMode_signal(bool _t1)
{
    void *_a[] = { nullptr, const_cast<void*>(reinterpret_cast<const void*>(&_t1)) };
    QMetaObject::activate(this, &staticMetaObject, 1, _a);
}

// SIGNAL 2
void Widget::sendSerial_signal(QString _t1)
{
    void *_a[] = { nullptr, const_cast<void*>(reinterpret_cast<const void*>(&_t1)) };
    QMetaObject::activate(this, &staticMetaObject, 2, _a);
}

// SIGNAL 3
void Widget::updatePlot_signal()
{
    QMetaObject::activate(this, &staticMetaObject, 3, nullptr);
}

// SIGNAL 4
void Widget::sendSaveFile_signal(QString _t1, QStringList _t2)
{
    void *_a[] = { nullptr, const_cast<void*>(reinterpret_cast<const void*>(&_t1)), const_cast<void*>(reinterpret_cast<const void*>(&_t2)) };
    QMetaObject::activate(this, &staticMetaObject, 4, _a);
}
QT_WARNING_POP
QT_END_MOC_NAMESPACE
